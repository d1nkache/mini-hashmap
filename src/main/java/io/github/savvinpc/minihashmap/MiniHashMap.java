package io.github.savvinpc.minihashmap;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;


public class MiniHashMap <K, V> {
    int n;
    Node<K, V>[] buckets;

    public static final int DEFAULT_SIZE = 16;

    public MiniHashMap(int n) {
        if (n <= 0 || (n & (n - 1)) != 0) {
            throw new IllegalArgumentException("Размер должен быть степенью двойки");
        }

        this.n = n;
        @SuppressWarnings("unchecked")
        Node<K, V>[] newBuckets = (Node<K, V>[]) new Node[n];
        this.buckets = newBuckets;
    }

    public MiniHashMap() {
        this.n = DEFAULT_SIZE;

        @SuppressWarnings("unchecked")
        Node<K, V>[] newBuckets = (Node<K, V>[]) new Node[DEFAULT_SIZE];
        this.buckets = newBuckets;
    }

    @Getter
    @Setter
    @AllArgsConstructor
    private static class Node<K, V> {
        private int hash;
        private K key;
        private V value;
        private Node<K, V> next;

        public boolean insertValue(int hash, K key, V value) {
            Node<K, V> current = this;
            Node<K, V> prev = null;

            while (current != null) {
                if (current.hash == hash && Objects.equals(current.key, key)) {
                    current.value = value;
                    return true;
                }

                prev = current;
                current = current.next;
            }

            prev.next = new Node<K, V>(hash, key, value, null);
            return true;
        }

        @Nullable
        public V get(int hash, K key) {
            Node<K, V> current = this;

            while (current != null) {
                if (current.hash == hash && Objects.equals(current.key, key)) {
                    return current.value;
                }

                current = current.next;
             }

            return null;
        }
    }

    public boolean put(K key, V value) {
        int hash = this.hash(key);
        int index = hash & (this.n - 1);

        Node<K, V> node = this.buckets[index];

        if (node == null) {
            Node<K, V> newNode = new Node<>(hash, key, value, null);
            this.buckets[index] = newNode;

            return true;
        }

        return node.insertValue(hash, key, value);
    }

    @Nullable
    public V get(K key) {
        int hash = this.hash(key);
        int index = hash & (this.n - 1);

        Node<K, V> node = this.buckets[index];

        if (node == null) {
            return null;
        }

        return node.get(hash, key);
    }

    private int hash(K key) {
        int h;
        return key == null ? 0 : (h = key.hashCode()) ^ (h >>> 16);
    }
}
