package com.kenter7317.converter;

import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Map 타입 변환을 담당하는 클래스.
 * Map&lt;String, User&gt;, Map&lt;String, Map&lt;String, ...&gt;&gt; 등 재귀적 무한 중첩을 지원합니다.
 */
public final class MapConverter {

    private MapConverter() {}

    @SuppressWarnings("unchecked")
    public static <K, V> Map<K, V> convert(Object value,
                                            Class<K> keyType, Class<V> valueType,
                                            Type keyGenericType, Type valueGenericType) {
        if (value == null) return null;
        
        if (!(value instanceof Map)) {
            System.err.println("[Registry] Warning: Expected Map but got " + value.getClass().getName());
            return null;
        }

        Map<?, ?> sourceMap = (Map<?, ?>) value;
        Map<K, V> result = new LinkedHashMap<>();

        for (Map.Entry<?, ?> entry : sourceMap.entrySet()) {
            K convertedKey = (K) RegistryConverter.convert(entry.getKey(), keyType, keyGenericType);
            V convertedValue = (V) RegistryConverter.convert(entry.getValue(), valueType, valueGenericType);
            result.put(convertedKey, convertedValue);
        }
        
        return result;
    }
}
