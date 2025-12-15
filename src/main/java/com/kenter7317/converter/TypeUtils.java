package com.kenter7317.converter;

import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;

/**
 * 타입 관련 유틸리티 메서드를 제공하는 클래스.
 */
public final class TypeUtils {

    private TypeUtils() {}

    public static boolean isPrimitiveOrWrapper(Class<?> type) {
        return type.isPrimitive() ||
               type == Integer.class || type == Long.class ||
               type == Double.class || type == Float.class ||
               type == Boolean.class || type == Byte.class ||
               type == Short.class || type == Character.class;
    }

    public static Class<?> getClassFromType(Type type) {
        if (type instanceof Class) {
            return (Class<?>) type;
        } else if (type instanceof ParameterizedType) {
            return (Class<?>) ((ParameterizedType) type).getRawType();
        } else if (type instanceof WildcardType) {
            Type[] bounds = ((WildcardType) type).getUpperBounds();
            if (bounds.length > 0) {
                return getClassFromType(bounds[0]);
            }
        } else if (type instanceof TypeVariable) {
            Type[] bounds = ((TypeVariable<?>) type).getBounds();
            if (bounds.length > 0) {
                return getClassFromType(bounds[0]);
            }
        }
        return Object.class;
    }

    public static Method findSetter(Class<?> clazz, String fieldName, Class<?> paramType) {
        String setterName = "set" + capitalize(fieldName);
        
        try {
            return clazz.getMethod(setterName, paramType);
        } catch (NoSuchMethodException e) {
            for (Method method : clazz.getMethods()) {
                if (method.getName().equals(setterName) && method.getParameterCount() == 1) {
                    Class<?> methodParamType = method.getParameterTypes()[0];
                    if (methodParamType.isAssignableFrom(paramType) || isAssignableWithAutoboxing(methodParamType, paramType)) {
                        return method;
                    }
                }
            }
            return null;
        }
    }

    public static String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    private static boolean isAssignableWithAutoboxing(Class<?> target, Class<?> source) {
        if (target == int.class) return source == Integer.class;
        if (target == long.class) return source == Long.class;
        if (target == double.class) return source == Double.class;
        if (target == float.class) return source == Float.class;
        if (target == boolean.class) return source == Boolean.class;
        if (target == byte.class) return source == Byte.class;
        if (target == short.class) return source == Short.class;
        if (target == char.class) return source == Character.class;
        
        if (target == Integer.class) return source == int.class;
        if (target == Long.class) return source == long.class;
        if (target == Double.class) return source == double.class;
        if (target == Float.class) return source == float.class;
        if (target == Boolean.class) return source == boolean.class;
        if (target == Byte.class) return source == byte.class;
        if (target == Short.class) return source == short.class;
        if (target == Character.class) return source == char.class;
        
        return false;
    }
}
