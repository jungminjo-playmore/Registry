package com.kenter7317.converter;

import com.kenter7317.domain.Address;
import com.kenter7317.domain.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ObjectConverter 테스트")
class ObjectConverterTest {

    @Test
    @DisplayName("null 입력 시 null 반환")
    void testNullInput() {
        assertNull(ObjectConverter.convert(null, User.class));
    }

    @Test
    @DisplayName("이미 올바른 타입인 경우 그대로 반환")
    void testAlreadyCorrectType() {
        User user = new User();
        user.setName("Test");
        assertSame(user, ObjectConverter.convert(user, User.class));
    }

    @Test
    @DisplayName("기본 타입은 PrimitiveConverter로 위임")
    void testDelegateToPrimitiveConverter() {
        assertEquals("hello", ObjectConverter.convert("hello", String.class));
        assertEquals(42, ObjectConverter.convert("42", Integer.class));
    }

    @Test
    @DisplayName("간단한 객체 변환")
    void testSimpleObjectConversion() {
        Map<String, Object> map = new HashMap<>();
        map.put("name", "John");
        map.put("age", 30);

        User user = ObjectConverter.convert(map, User.class);

        assertNotNull(user);
        assertEquals("John", user.getName());
        assertEquals(30, user.getAge());
    }

    @Test
    @DisplayName("중첩 객체 변환 (User with Address)")
    void testNestedObjectConversion() {
        Map<String, Object> addressMap = new HashMap<>();
        addressMap.put("city", "Seoul");
        addressMap.put("zipCode", "12345");
        addressMap.put("street", "Gangnam-ro");

        Map<String, Object> userMap = new HashMap<>();
        userMap.put("name", "Alice");
        userMap.put("age", 25);
        userMap.put("address", addressMap);

        User user = ObjectConverter.convert(userMap, User.class);

        assertNotNull(user);
        assertEquals("Alice", user.getName());
        assertEquals(25, user.getAge());
        assertNotNull(user.getAddress());
        assertEquals("Seoul", user.getAddress().getCity());
        assertEquals("12345", user.getAddress().getZipCode());
        assertEquals("Gangnam-ro", user.getAddress().getStreet());
    }

    @Test
    @DisplayName("List 필드를 가진 객체 변환")
    void testObjectWithListField() {
        Map<String, Object> userMap = new HashMap<>();
        userMap.put("name", "Bob");
        userMap.put("age", 28);
        userMap.put("tags", List.of("developer", "gamer"));

        User user = ObjectConverter.convert(userMap, User.class);

        assertNotNull(user);
        assertEquals("Bob", user.getName());
        assertNotNull(user.getTags());
        assertEquals(2, user.getTags().size());
        assertTrue(user.getTags().contains("developer"));
        assertTrue(user.getTags().contains("gamer"));
    }

    @Test
    @DisplayName("빈 Map 입력 시 기본 값 객체 반환")
    void testEmptyMapInput() {
        Map<String, Object> emptyMap = new HashMap<>();

        User user = ObjectConverter.convert(emptyMap, User.class);

        assertNotNull(user);
        assertNull(user.getName());
        assertEquals(0, user.getAge());
    }

    @Test
    @DisplayName("Map이 아닌 값 입력 시 null 반환")
    void testNonMapInput() {
        assertNull(ObjectConverter.convert("not a map", User.class));
        assertNull(ObjectConverter.convert(123, User.class));
    }

    @Test
    @DisplayName("Address 객체 변환")
    void testAddressConversion() {
        Map<String, Object> map = new HashMap<>();
        map.put("city", "Busan");
        map.put("zipCode", "54321");
        map.put("street", "Haeundae-ro");

        Address address = ObjectConverter.convert(map, Address.class);

        assertNotNull(address);
        assertEquals("Busan", address.getCity());
        assertEquals("54321", address.getZipCode());
        assertEquals("Haeundae-ro", address.getStreet());
    }

    @Test
    @DisplayName("존재하지 않는 필드는 무시")
    void testNonExistentFieldIgnored() {
        Map<String, Object> map = new HashMap<>();
        map.put("name", "Test");
        map.put("nonExistentField", "value");

        User user = ObjectConverter.convert(map, User.class);

        assertNotNull(user);
        assertEquals("Test", user.getName());
    }
}
