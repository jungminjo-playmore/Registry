package com.kenter7317.converter;

/**
 * 기본 타입 변환을 담당하는 클래스.
 * String, int, long, double, float, boolean 및 wrapper 클래스를 지원합니다.
 */
public final class PrimitiveConverter {

    private PrimitiveConverter() {}

    @SuppressWarnings("unchecked")
    public static <T> T convert(Object value, Class<T> targetType) {
        if (value == null) return null;
        if (targetType.isInstance(value)) return (T) value;

        try {
            String str = value.toString();
            
            if (targetType == String.class) return (T) str;
            if (targetType == Integer.class || targetType == int.class) return (T) Integer.valueOf(str);
            if (targetType == Long.class || targetType == long.class) return (T) Long.valueOf(str);
            if (targetType == Double.class || targetType == double.class) return (T) Double.valueOf(str);
            if (targetType == Float.class || targetType == float.class) return (T) Float.valueOf(str);
            if (targetType == Boolean.class || targetType == boolean.class) return (T) Boolean.valueOf(str);
            if (targetType == Byte.class || targetType == byte.class) return (T) Byte.valueOf(str);
            if (targetType == Short.class || targetType == short.class) return (T) Short.valueOf(str);
            if (targetType == Character.class || targetType == char.class) {
                return (T) Character.valueOf(str.isEmpty() ? '\0' : str.charAt(0));
            }
        } catch (Exception e) {
            System.err.println("[Registry] Warning: Failed to convert '" + value + "' to " + targetType.getName() + " - " + e.getMessage());
            return null;
        }
        
        return (T) value;
    }
}
