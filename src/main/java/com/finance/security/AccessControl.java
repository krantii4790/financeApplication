package com.finance.security;

public class AccessControl {

    public static void checkAdmin(String role) {
        if (!role.equalsIgnoreCase("ADMIN")) {
            throw new RuntimeException("Only ADMIN allowed");
        }
    }

    public static void checkViewer(String role) {
        if (!(role.equalsIgnoreCase("VIEWER") ||
              role.equalsIgnoreCase("ANALYST") ||
              role.equalsIgnoreCase("ADMIN"))) {
            throw new RuntimeException("Unauthorized");
        }
    }
}