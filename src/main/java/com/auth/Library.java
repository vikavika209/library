package com.auth;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Library {
    private static final Map<Integer, Book> store = new LinkedHashMap<>();
    private static int seq = 1;

    private static void add(String arg) {
        String[] parts = arg.split("\\|", 2);
        String title = parts.length > 0 ? parts[0].trim() : "";
        String author = parts.length > 1 ? parts[1].trim() : "";
        Book b = new Book(seq++, title, author);
        store.put(b.id, b);
        System.out.println("ADDED " + b.id);
    }

    private static void list() {
        if (store.isEmpty()) {
            System.out.println();
            return;
        }
        store.values().forEach(b -> System.out.println(b));
    }

    private static void get(String idStr) {
        try {
            int id = Integer.parseInt(idStr.trim());
            Book b = store.get(id);
            if (b != null) {
                System.out.println(b);
            } else {
                System.out.println();
            }
        } catch (NumberFormatException e) {
            System.out.println();
        }
    }

    private static void delete(String idStr) {
        try {
            int id = Integer.parseInt(idStr.trim());
            Book removed = store.remove(id);
            if (removed != null) {
                System.out.println("DELETED " + id);
            } else {
                System.out.println();
            }
        } catch (NumberFormatException e) {
            System.out.println();
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line;

        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;

            String cmd, rest = "";
            int space = line.indexOf(' ');
            if (space >= 0) {
                cmd = line.substring(0, space).toLowerCase(Locale.ROOT);
                rest = line.substring(space + 1);
            } else {
                cmd = line.toLowerCase(Locale.ROOT);
            }

            switch (cmd) {
                case "add" -> add(rest);
                case "list" -> list();
                case "get" -> get(rest);
                case "delete" -> delete(rest);
                default -> System.out.println();
            }
        }
    }
}