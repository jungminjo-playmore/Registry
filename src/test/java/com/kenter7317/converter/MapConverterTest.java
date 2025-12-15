package com.kenter7317.converter;

import com.kenter7317.domain.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("MapConverter 테스트")
class MapConverterTest {

    @Test
    @DisplayName("null 입력 시 null 반환")
    void testNullInput() {
        assertNull(MapConverter.convert(null, String.class, String.class, String.class, String.class));
    }

    @Test
    @DisplayName("Map<String, String> 변환")
    void testStringStringMapConversion() {
        Map<String, Object> source = new LinkedHashMap<>();
        source.put("key1", "value1");
        source.put("key2", "value2");
        source.put("key3", "value3");

        Map<String, String> result = MapConverter.convert(
                source, String.class, String.class, String.class, String.class);

        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals("value1", result.get("key1"));
        assertEquals("value2", result.get("key2"));
        assertEquals("value3", result.get("key3"));
    }

    @Test
    @DisplayName("Map<String, Integer> 변환")
    void testStringIntegerMapConversion() {
        Map<String, Object> source = new LinkedHashMap<>();
        source.put("one", 1);
        source.put("two", 2);
        source.put("three", 3);

        Map<String, Integer> result = MapConverter.convert(
                source, String.class, Integer.class, String.class, Integer.class);

        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals(1, result.get("one"));
        assertEquals(2, result.get("two"));
        assertEquals(3, result.get("three"));
    }

    @Test
    @DisplayName("Map<String, User> 변환")
    void testStringUserMapConversion() {
        Map<String, Object> adminMap = new HashMap<>();
        adminMap.put("name", "Admin");
        adminMap.put("age", 99);

        Map<String, Object> guestMap = new HashMap<>();
        guestMap.put("name", "Guest");
        guestMap.put("age", 1);

        Map<String, Object> source = new LinkedHashMap<>();
        source.put("admin", adminMap);
        source.put("guest", guestMap);

        Map<String, User> result = MapConverter.convert(
                source, String.class, User.class, String.class, User.class);

        assertNotNull(result);
        assertEquals(2, result.size());
        
        User admin = result.get("admin");
        assertNotNull(admin);
        assertEquals("Admin", admin.getName());
        assertEquals(99, admin.getAge());

        User guest = result.get("guest");
        assertNotNull(guest);
        assertEquals("Guest", guest.getName());
        assertEquals(1, guest.getAge());
    }

    @Test
    @DisplayName("Map<String, Map<String, String>> 중첩 Map 변환")
    void testNestedMapConversion() {
        Map<String, Object> inner = new LinkedHashMap<>();
        inner.put("innerKey", "innerValue");

        Map<String, Object> source = new LinkedHashMap<>();
        source.put("outer", inner);

        Map<String, Map> result = MapConverter.convert(
                source, String.class, Map.class, String.class, Map.class);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertNotNull(result.get("outer"));
        assertEquals("innerValue", result.get("outer").get("innerKey"));
    }

    @Test
    @DisplayName("재귀적 Map 변환 (level1 > level2 > level3)")
    void testRecursiveMapConversion() {
        Map<String, Object> level3 = new LinkedHashMap<>();
        level3.put("finalValue", "deep-success");

        Map<String, Object> level2 = new LinkedHashMap<>();
        level2.put("level3", level3);

        Map<String, Object> level1 = new LinkedHashMap<>();
        level1.put("level2", level2);

        Map<String, Object> source = new LinkedHashMap<>();
        source.put("level1", level1);

        Map<String, Map> result = MapConverter.convert(
                source, String.class, Map.class, String.class, Map.class);

        assertNotNull(result);
        Map<?, ?> l1 = result.get("level1");
        assertNotNull(l1);
        Map<?, ?> l2 = (Map<?, ?>) l1.get("level2");
        assertNotNull(l2);
        Map<?, ?> l3 = (Map<?, ?>) l2.get("level3");
        assertNotNull(l3);
        assertEquals("deep-success", l3.get("finalValue"));
    }

    @Test
    @DisplayName("빈 Map 변환")
    void testEmptyMapConversion() {
        Map<String, Object> source = new LinkedHashMap<>();

        Map<String, String> result = MapConverter.convert(
                source, String.class, String.class, String.class, String.class);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Map이 아닌 입력 시 null 반환")
    void testNonMapInput() {
        assertNull(MapConverter.convert("not a map", String.class, String.class, String.class, String.class));
        assertNull(MapConverter.convert(123, String.class, String.class, String.class, String.class));
    }

    @Test
    @DisplayName("순서 보존 (LinkedHashMap)")
    void testOrderPreservation() {
        Map<String, Object> source = new LinkedHashMap<>();
        source.put("first", "1");
        source.put("second", "2");
        source.put("third", "3");

        Map<String, String> result = MapConverter.convert(
                source, String.class, String.class, String.class, String.class);

        assertNotNull(result);
        var keys = result.keySet().toArray(new String[0]);
        assertEquals("first", keys[0]);
        assertEquals("second", keys[1]);
        assertEquals("third", keys[2]);
    }
}
