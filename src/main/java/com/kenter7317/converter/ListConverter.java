package com.kenter7317.converter;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 * List 타입 변환을 담당하는 클래스.
 * List&lt;String&gt;, List&lt;User&gt;, List&lt;List&lt;T&gt;&gt;, List&lt;Map&lt;K,V&gt;&gt; 등 재귀적 변환을 지원합니다.
 */
public final class ListConverter {

    private ListConverter() {}

    @SuppressWarnings("unchecked")
    public static <T> List<T> convert(Object value, Class<T> elementType, Type elementGenericType) {
        if (value == null) return null;
        
        if (!(value instanceof List)) {
            System.err.println("[Registry] Warning: Expected List but got " + value.getClass().getName());
            return null;
        }

        List<?> sourceList = (List<?>) value;
        List<T> result = new ArrayList<>(sourceList.size());

        for (Object item : sourceList) {
            T converted = (T) RegistryConverter.convert(item, elementType, elementGenericType);
            result.add(converted);
        }
        
        return result;
    }
}
