package com.kenter7317.converter;

import com.kenter7317.domain.Address;
import com.kenter7317.domain.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("RegistryConverter 통합 테스트")
class RegistryConverterTest {

    private List<String> stringListField;
    private List<User> userListField;
    private List<List<String>> nestedListField;
    private Map<String, String> stringMapField;
    private Map<String, User> userMapField;
    private Map<String, Map<String, String>> nestedMapField;
    private Map<String, List<User>> mapWithListField;
    private String[] stringArrayField;
    private User[] userArrayField;
    private int[] intArrayField;

    private Type getGenericType(String fieldName) throws NoSuchFieldException {
        Field field = RegistryConverterTest.class.getDeclaredField(fieldName);
        return field.getGenericType();
    }

    @Test
    @DisplayName("null 입력 시 null 반환")
    void testNullInput() {
        assertNull(RegistryConverter.convert(null, String.class, String.class));
        assertNull(RegistryConverter.convert(null, Integer.class, Integer.class));
    }

    @Test
    @DisplayName("기본 타입 변환")
    void testPrimitiveConversion() {
        assertEquals("hello", RegistryConverter.convert("hello", String.class, String.class));
        assertEquals(42, RegistryConverter.convert("42", Integer.class, Integer.class));
        assertEquals(42, RegistryConverter.convert("42", int.class, int.class));
        assertEquals(3.14, (Double) RegistryConverter.convert("3.14", Double.class, Double.class), 0.001);
        assertEquals(true, RegistryConverter.convert("true", Boolean.class, Boolean.class));
    }

    @Test
    @DisplayName("List<String> 변환")
    void testStringListConversion() throws NoSuchFieldException {
        List<Object> source = Arrays.asList("item1", "item2", "item3");
        Type genericType = getGenericType("stringListField");

        @SuppressWarnings("unchecked")
        List<String> result = (List<String>) RegistryConverter.convert(source, List.class, genericType);

        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals("item1", result.get(0));
    }

    @Test
    @DisplayName("List<User> 변환")
    void testUserListConversion() throws NoSuchFieldException {
        Map<String, Object> user1 = new HashMap<>();
        user1.put("name", "User1");
        user1.put("age", 20);

        List<Object> source = Arrays.asList(user1);
        Type genericType = getGenericType("userListField");

        @SuppressWarnings("unchecked")
        List<User> result = (List<User>) RegistryConverter.convert(source, List.class, genericType);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("User1", result.get(0).getName());
        assertEquals(20, result.get(0).getAge());
    }

    @Test
    @DisplayName("Map<String, String> 변환")
    void testStringMapConversion() throws NoSuchFieldException {
        Map<String, Object> source = new LinkedHashMap<>();
        source.put("key1", "value1");
        source.put("key2", "value2");
        Type genericType = getGenericType("stringMapField");

        @SuppressWarnings("unchecked")
        Map<String, String> result = (Map<String, String>) RegistryConverter.convert(source, Map.class, genericType);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("value1", result.get("key1"));
    }

    @Test
    @DisplayName("Map<String, User> 변환")
    void testUserMapConversion() throws NoSuchFieldException {
        Map<String, Object> userMap = new HashMap<>();
        userMap.put("name", "Admin");
        userMap.put("age", 99);

        Map<String, Object> source = new LinkedHashMap<>();
        source.put("admin", userMap);
        Type genericType = getGenericType("userMapField");

        @SuppressWarnings("unchecked")
        Map<String, User> result = (Map<String, User>) RegistryConverter.convert(source, Map.class, genericType);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertNotNull(result.get("admin"));
        assertEquals("Admin", result.get("admin").getName());
    }

    @Test
    @DisplayName("Map<String, Map<String, String>> 중첩 Map 변환")
    void testNestedMapConversion() throws NoSuchFieldException {
        Map<String, Object> inner = new LinkedHashMap<>();
        inner.put("innerKey", "innerValue");

        Map<String, Object> source = new LinkedHashMap<>();
        source.put("outer", inner);
        Type genericType = getGenericType("nestedMapField");

        @SuppressWarnings("unchecked")
        Map<String, Map<String, String>> result = 
            (Map<String, Map<String, String>>) RegistryConverter.convert(source, Map.class, genericType);

        assertNotNull(result);
        assertNotNull(result.get("outer"));
        assertEquals("innerValue", result.get("outer").get("innerKey"));
    }

    @Test
    @DisplayName("Map<String, List<User>> 복합 타입 변환")
    void testMapWithListConversion() throws NoSuchFieldException {
        Map<String, Object> user1 = new HashMap<>();
        user1.put("name", "Dev1");
        user1.put("age", 25);

        Map<String, Object> user2 = new HashMap<>();
        user2.put("name", "Dev2");
        user2.put("age", 30);

        List<Object> userList = Arrays.asList(user1, user2);

        Map<String, Object> source = new LinkedHashMap<>();
        source.put("engineering", userList);
        Type genericType = getGenericType("mapWithListField");

        @SuppressWarnings("unchecked")
        Map<String, List<User>> result = 
            (Map<String, List<User>>) RegistryConverter.convert(source, Map.class, genericType);

        assertNotNull(result);
        assertNotNull(result.get("engineering"));
        assertEquals(2, result.get("engineering").size());
        assertEquals("Dev1", result.get("engineering").get(0).getName());
        assertEquals("Dev2", result.get("engineering").get(1).getName());
    }

    @Test
    @DisplayName("String[] 배열 변환")
    void testStringArrayConversion() throws NoSuchFieldException {
        List<Object> source = Arrays.asList("arr1", "arr2", "arr3");

        String[] result = (String[]) RegistryConverter.convert(source, String[].class, String[].class);

        assertNotNull(result);
        assertEquals(3, result.length);
        assertEquals("arr1", result[0]);
    }

    @Test
    @DisplayName("User[] 배열 변환")
    void testUserArrayConversion() throws NoSuchFieldException {
        Map<String, Object> user1 = new HashMap<>();
        user1.put("name", "ArrayUser1");
        user1.put("age", 21);

        List<Object> source = Arrays.asList(user1);

        User[] result = (User[]) RegistryConverter.convert(source, User[].class, User[].class);

        assertNotNull(result);
        assertEquals(1, result.length);
        assertEquals("ArrayUser1", result[0].getName());
    }

    @Test
    @DisplayName("int[] primitive 배열 변환")
    void testIntArrayConversion() throws NoSuchFieldException {
        List<Object> source = Arrays.asList(10, 20, 30);

        int[] result = (int[]) RegistryConverter.convert(source, int[].class, int[].class);

        assertNotNull(result);
        assertEquals(3, result.length);
        assertEquals(10, result[0]);
    }

    @Test
    @DisplayName("커스텀 객체 변환")
    void testCustomObjectConversion() {
        Map<String, Object> addressMap = new HashMap<>();
        addressMap.put("city", "Seoul");
        addressMap.put("zipCode", "12345");
        addressMap.put("street", "Gangnam-ro");

        Map<String, Object> source = new HashMap<>();
        source.put("name", "Alice");
        source.put("age", 25);
        source.put("address", addressMap);

        User result = (User) RegistryConverter.convert(source, User.class, User.class);

        assertNotNull(result);
        assertEquals("Alice", result.getName());
        assertEquals(25, result.getAge());
        assertNotNull(result.getAddress());
        assertEquals("Seoul", result.getAddress().getCity());
    }

    @Test
    @DisplayName("genericType 없이 List 변환 시 원본 반환")
    void testListWithoutGenericType() {
        List<Object> source = Arrays.asList("item1", "item2");

        Object result = RegistryConverter.convert(source, List.class, List.class);

        assertSame(source, result);
    }

    @Test
    @DisplayName("genericType 없이 Map 변환 시 원본 반환")
    void testMapWithoutGenericType() {
        Map<String, Object> source = new LinkedHashMap<>();
        source.put("key", "value");

        Object result = RegistryConverter.convert(source, Map.class, Map.class);

        assertSame(source, result);
    }
}
