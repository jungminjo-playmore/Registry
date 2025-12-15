package com.kenter7317.converter;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;

/**
 * 커스텀 객체 변환을 담당하는 클래스.
 * Map을 커스텀 객체로 변환하며, setter 메서드를 통해 값을 주입합니다.
 *
 * <h2>요구사항</h2>
 * <ul>
 *   <li>기본 생성자 필수: {@code public MyClass() {}}</li>
 *   <li>setter 메서드 필수: {@code public void setFieldName(Type value)}</li>
 * </ul>
 */
public final class ObjectConverter {

    private ObjectConverter() {}

    @SuppressWarnings("unchecked")
    public static <T> T convert(Object value, Class<T> targetType) {
        if (value == null) return null;
        if (targetType.isInstance(value)) return (T) value;

        if (TypeUtils.isPrimitiveOrWrapper(targetType) || targetType == String.class) {
            return PrimitiveConverter.convert(value, targetType);
        }

        if (!(value instanceof Map)) {
            System.err.println("[Registry] Warning: Expected Map for object conversion but got " + value.getClass().getName());
            return null;
        }

        return mapToObject((Map<String, Object>) value, targetType);
    }

    private static <T> T mapToObject(Map<String, Object> map, Class<T> targetType) {
        try {
            T instance = targetType.getDeclaredConstructor().newInstance();

            for (Field field : targetType.getDeclaredFields()) {
                String fieldName = field.getName();
                Object value = map.get(fieldName);

                if (value == null) continue;

                Method setter = TypeUtils.findSetter(targetType, fieldName, field.getType());
                if (setter != null) {
                    Object converted = RegistryConverter.convert(value, field.getType(), field.getGenericType());
                    if (converted != null) {
                        setter.invoke(instance, converted);
                    }
                } else {
                    System.err.println("[Registry] Warning: No setter found for field '" + fieldName + "' in " + targetType.getName());
                }
            }
            
            return instance;
        } catch (NoSuchMethodException e) {
            System.err.println("[Registry] Warning: No default constructor found for " + targetType.getName() + ". Default constructor is required.");
            return null;
        } catch (Exception e) {
            System.err.println("[Registry] Warning: Failed to create instance of " + targetType.getName() + " - " + e.getMessage());
            return null;
        }
    }
}
