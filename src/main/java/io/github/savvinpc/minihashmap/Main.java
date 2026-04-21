package io.github.savvinpc.minihashmap;

public class Main {
    public static void main(String[] args) {
        MiniHashMap<String, Integer> map = new MiniHashMap<>();

        map.put("one", 1);
        map.put("two", 2);
        map.put("one", 10);

        System.out.println("one = " + map.get("one"));
        System.out.println("two = " + map.get("two"));
        System.out.println("missing = " + map.get("missing"));
    }
}
