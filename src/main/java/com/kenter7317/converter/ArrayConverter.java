package com.kenter7317.converter;

import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.List;

/**
 * 배열 타입 변환을 담당하는 클래스.
 * String[], int[], User[] 등 모든 배열 타입을 지원합니다.
 */
public final class ArrayConverter {

    private ArrayConverter() {}

    @SuppressWarnings("unchecked")
    public static <T> T[] convert(Object value, Class<T> componentType, Type componentGenericType) {
        if (value == null) return null;
        
        if (!(value instanceof List)) {
            System.err.println("[Registry] Warning: Expected List for array conversion but got " + value.getClass().getName());
            return null;
        }

        List<?> sourceList = (List<?>) value;
        T[] result = (T[]) Array.newInstance(componentType, sourceList.size());

        for (int i = 0; i < sourceList.size(); i++) {
            Object converted = RegistryConverter.convert(sourceList.get(i), componentType, componentGenericType);
            result[i] = (T) converted;
        }
        
        return result;
    }

    public static Object convertPrimitiveArray(Object value, Class<?> componentType) {
        if (value == null) return null;
        
        if (!(value instanceof List)) {
            System.err.println("[Registry] Warning: Expected List for primitive array conversion but got " + value.getClass().getName());
            return null;
        }

        List<?> sourceList = (List<?>) value;
        Object result = Array.newInstance(componentType, sourceList.size());

        for (int i = 0; i < sourceList.size(); i++) {
            Object converted = PrimitiveConverter.convert(sourceList.get(i), componentType);
            Array.set(result, i, converted);
        }
        
        return result;
    }
}
