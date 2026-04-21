package io.github.savvinpc.minihashmap;

import org.junit.jupiter.api.Test;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MiniHashMapTest {

    @Test
    void putsAndGetsValuesByKey() {
        MiniHashMap<String, Integer> map = new MiniHashMap<>();

        assertTrue(map.put("one", 1));
        assertTrue(map.put("two", 2));

        assertEquals(1, map.get("one"));
        assertEquals(2, map.get("two"));
    }

    @Test
    void updatesValueWhenKeyAlreadyExists() {
        MiniHashMap<String, Integer> map = new MiniHashMap<>();

        map.put("one", 1);
        map.put("one", 10);

        assertEquals(10, map.get("one"));
    }

    @Test
    void returnsNullWhenKeyIsMissing() {
        MiniHashMap<String, Integer> map = new MiniHashMap<>();

        map.put("one", 1);

        assertNull(map.get("missing"));
    }

    @Test
    void supportsNullKey() {
        MiniHashMap<String, String> map = new MiniHashMap<>();

        map.put(null, "empty key");
        map.put(null, "updated empty key");

        assertEquals("updated empty key", map.get(null));
    }

    @Test
    void keepsValuesWhenKeysHaveSameHash() {
        MiniHashMap<CollisionKey, String> map = new MiniHashMap<>(2);

        CollisionKey first = new CollisionKey("first");
        CollisionKey second = new CollisionKey("second");

        map.put(first, "alpha");
        map.put(second, "beta");

        assertEquals("alpha", map.get(first));
        assertEquals("beta", map.get(second));
    }

    @Test
    void rejectsCapacityThatIsNotPowerOfTwo() {
        assertThrows(IllegalArgumentException.class, () -> new MiniHashMap<>(0));
        assertThrows(IllegalArgumentException.class, () -> new MiniHashMap<>(3));
        assertThrows(IllegalArgumentException.class, () -> new MiniHashMap<>(-8));
    }

    private static class CollisionKey {
        private final String value;

        private CollisionKey(String value) {
            this.value = value;
        }

        @Override
        public int hashCode() {
            return 1;
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }

            if (!(object instanceof CollisionKey other)) {
                return false;
            }

            return Objects.equals(value, other.value);
        }
    }
}
