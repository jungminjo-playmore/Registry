package com.kenter7317.loader;

import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * YAML 파일 로드 및 캐싱을 담당하는 유틸리티 클래스.
 *
 * <p>클래스패스에서 YAML 파일을 로드하고, 동일한 파일에 대한 반복 로드를 방지하기 위해 캐싱합니다.</p>
 *
 * <h2>사용 예시</h2>
 * <pre>{@code
 * Map<String, Object> config = YamlLoader.load("registry");  // registry.yml 로드
 * String value = (String) config.get("someKey");
 * }</pre>
 *
 * @see com.kenter7317.Registry
 */
public final class YamlLoader {

    private static final Map<String, Map<String, Object>> CACHE = new ConcurrentHashMap<>();

    private YamlLoader() {}

    /**
     * 지정된 키에 해당하는 YAML 파일을 로드합니다.
     *
     * <p>파일명은 {@code {key}.yml} 형식으로 클래스패스에서 검색됩니다.</p>
     *
     * @param key YAML 파일명 (확장자 제외)
     * @return YAML 파일의 내용을 담은 Map. 파일이 없으면 빈 Map 반환
     */
    @SuppressWarnings("unchecked")
    public static Map<String, Object> load(String key) {
        return CACHE.computeIfAbsent(key, k -> {
            String fileName = k + ".yml";
            InputStream is = YamlLoader.class.getClassLoader().getResourceAsStream(fileName);

            if (is == null) {
                System.err.println("[Registry] Warning: " + fileName + " not found in classpath");
                return new HashMap<>();
            }

            Yaml yaml = new Yaml();
            Map<String, Object> data = yaml.load(is);
            return data != null ? data : new HashMap<>();
        });
    }

    /**
     * 캐시를 비웁니다. 주로 테스트 용도로 사용됩니다.
     */
    public static void clearCache() {
        CACHE.clear();
    }
}
