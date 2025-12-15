package com.kenter7317.converter;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

/**
 * 타입 변환의 통합 진입점.
 * 타입에 따라 적절한 Converter로 위임하여 변환을 수행합니다.
 *
 * <h2>지원 타입</h2>
 * <ul>
 *   <li>기본 타입: String, int, long, double, float, boolean 및 wrapper</li>
 *   <li>배열: String[], User[] 등</li>
 *   <li>List: List&lt;String&gt;, List&lt;User&gt;, List&lt;List&lt;T&gt;&gt; 등</li>
 *   <li>Map: Map&lt;String, User&gt;, Map&lt;String, Map&lt;...&gt;&gt; 등 (재귀적 무한 중첩)</li>
 *   <li>커스텀 객체: User, Address 등 (기본 생성자 + setter 필수)</li>
 * </ul>
 *
 * @see PrimitiveConverter
 * @see ArrayConverter
 * @see ListConverter
 * @see MapConverter
 * @see ObjectConverter
 */
public final class RegistryConverter {

    private RegistryConverter() {}

    @SuppressWarnings("unchecked")
    public static Object convert(Object value, Class<?> rawType, Type genericType) {
        if (value == null) return null;

        if (TypeUtils.isPrimitiveOrWrapper(rawType) || rawType == String.class) {
            return PrimitiveConverter.convert(value, rawType);
        }

        if (rawType.isArray()) {
            Class<?> componentType = rawType.getComponentType();
            if (componentType.isPrimitive()) {
                return ArrayConverter.convertPrimitiveArray(value, componentType);
            }
            return ArrayConverter.convert(value, componentType, componentType);
        }

        if (List.class.isAssignableFrom(rawType)) {
            if (genericType instanceof ParameterizedType) {
                ParameterizedType pt = (ParameterizedType) genericType;
                Type elementType = pt.getActualTypeArguments()[0];
                Class<?> elementClass = TypeUtils.getClassFromType(elementType);
                return ListConverter.convert(value, elementClass, elementType);
            }
            return value;
        }

        if (Map.class.isAssignableFrom(rawType)) {
            if (genericType instanceof ParameterizedType) {
                ParameterizedType pt = (ParameterizedType) genericType;
                Type[] typeArgs = pt.getActualTypeArguments();
                Class<?> keyClass = TypeUtils.getClassFromType(typeArgs[0]);
                Class<?> valueClass = TypeUtils.getClassFromType(typeArgs[1]);
                return MapConverter.convert(value, keyClass, valueClass, typeArgs[0], typeArgs[1]);
            }
            return value;
        }

        return ObjectConverter.convert(value, rawType);
    }
}
