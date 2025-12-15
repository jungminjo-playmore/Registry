package com.kenter7317;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * YAML 파일에서 값을 읽어 필드에 주입하는 어노테이션.
 *
 * <h2>사용 예시</h2>
 * <pre>{@code
 * @Registry(value = "database.url", key = "config")
 * private static String dbUrl;
 *
 * @Registry(value = "app.name")
 * private String appName;
 * }</pre>
 *
 * <h2>초기화 방법</h2>
 * <ul>
 *   <li>static 필드: {@code RegistryInitializer.initStatic()} 호출</li>
 *   <li>instance 필드: {@code RegistryInitializer.initInstance(this)} 호출</li>
 * </ul>
 *
 * @see RegistryProcessor
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Registry {
    /**
     * YAML 파일에서 읽어올 키 이름.
     *
     * @return YAML 키 (예: "database.url", "app.name")
     */
    String value();

    /**
     * YAML 파일명 (확장자 제외).
     * <p>기본값은 "registry"이며, {@code registry.yml} 파일을 로드합니다.</p>
     *
     * @return YAML 파일명 (기본값: "registry")
     */
    String key() default "registry";
}
