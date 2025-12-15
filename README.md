# Registry

`@Registry` 어노테이션을 사용하여 YAML 파일의 값을 필드에 자동으로 주입하는 라이브러리입니다.

## 지원 타입

| 카테고리 | 타입 | 예시 |
|----------|------|------|
| 기본 타입 | String, int, long, double, float, boolean 및 wrapper | `String`, `Integer`, `int` |
| 배열 | 모든 타입의 배열 | `String[]`, `User[]`, `int[]` |
| List | 제네릭 List | `List<String>`, `List<User>`, `List<List<T>>` |
| Map | 제네릭 Map (재귀적 무한 중첩) | `Map<String, User>`, `Map<String, Map<String, ...>>` |
| 복합 타입 | List와 Map의 조합 | `Map<String, List<User>>`, `List<Map<String, User>>` |
| 커스텀 객체 | 기본 생성자 + setter가 있는 객체 | `User`, `Address` |
| 중첩 객체 | 객체 안의 객체 | `User.address` (Address 타입) |

## 사용 방법

### 1. Static 필드

```java
public class MyApp {
    static {
        RegistryInitializer.initStatic();
    }

    @Registry(value = "database.url", key = "config")
    private static String dbUrl;

    @Registry(value = "app.name")
    private static String appName;

    @Registry(value = "users")
    private static List<User> users;

    @Registry(value = "departments")
    private static Map<String, List<User>> departments;
}
```

### 2. Instance 필드

```java
public class MyService {
    @Registry(value = "service.timeout")
    private int timeout;

    @Registry(value = "service.config")
    private ServiceConfig config;

    public MyService() {
        RegistryInitializer.initInstance(this);
    }
}
```

### 3. 커스텀 객체 요구사항

커스텀 객체는 반드시 **기본 생성자**와 **setter 메서드**가 필요합니다:

```java
public class User {
    private String name;
    private int age;
    private Address address;
    private List<String> tags;

    public User() {}

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setAddress(Address address) { this.address = address; }
    public void setTags(List<String> tags) { this.tags = tags; }
}
```

### 4. YAML 파일 예시

```yaml
# registry.yml
app.name: MyApplication
service.timeout: 30

users:
  - name: Alice
    age: 25
    address:
      city: Seoul
      zipCode: "12345"
    tags:
      - developer
      - gamer

departments:
  engineering:
    - name: Dev1
      age: 28
    - name: Dev2
      age: 32
  sales:
    - name: Sales1
      age: 30
```

## 처리 흐름

```
[컴파일 타임]
┌─────────────────────────────────────────────────────────────┐
│ 1. RegistryProcessor가 @Registry 어노테이션이 붙은 필드 스캔 │
│ 2. 필드 정보 수집 (클래스명, 필드명, static 여부, key, value)│
│ 3. RegistryInitializer.java 소스 코드 자동 생성             │
│ 4. 생성된 소스가 함께 컴파일됨                               │
└─────────────────────────────────────────────────────────────┘
                              ↓
[런타임]
┌─────────────────────────────────────────────────────────────┐
│ 1. RegistryInitializer 클래스 로드 시 static 블록 실행      │
│ 2. YamlLoader가 YAML 파일을 로드 (캐싱 적용)               │
│ 3. RegistryConverter가 타입에 맞게 자동 변환               │
│ 4. 리플렉션으로 @Registry 필드에 값 주입                    │
└─────────────────────────────────────────────────────────────┘
```

## 프로젝트 구조

```
src/main/java/com/kenter7317/
├── Registry.java                    # @Registry 어노테이션
├── RegistryProcessor.java           # Annotation Processor (코드 생성)
├── converter/
│   ├── RegistryConverter.java       # 통합 변환 진입점
│   ├── PrimitiveConverter.java      # 기본 타입 변환
│   ├── ObjectConverter.java         # 커스텀 객체 변환 (setter 사용)
│   ├── ListConverter.java           # List 변환 (재귀적)
│   ├── MapConverter.java            # Map 변환 (재귀적 무한 중첩)
│   ├── ArrayConverter.java          # 배열 변환
│   └── TypeUtils.java               # 타입 유틸리티
└── loader/
    └── YamlLoader.java              # YAML 로드 및 캐싱
```

## 기능 요약

| 기능 | 설명 |
|------|------|
| Static 필드 | `initStatic()` 호출로 초기화 |
| Instance 필드 | `initInstance(this)` 호출로 초기화 |
| YAML 캐싱 | 동일 key의 YAML 파일은 한 번만 로드 |
| 재귀적 타입 변환 | 무한 중첩 Map/List 지원 |
| 커스텀 파일명 | `@Registry(key = "config")`로 config.yml 사용 |
| 파일 미발견 처리 | 경고 로그 출력, 필드는 null 유지 |

## 제약 사항

- Set 타입: 미지원
- 상속 필드: 미지원
- 커스텀 객체: 기본 생성자 + setter 메서드 필수

## 빌드

```bash
gradle build
```

## 다른 프로젝트에서 사용

```groovy
dependencies {
    implementation 'com.kenter7317:Registry:1.0.0-SNAPSHOT'
    annotationProcessor 'com.kenter7317:Registry:1.0.0-SNAPSHOT'
}
```
