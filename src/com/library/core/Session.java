package com.library.core;

public class Session {
    private static Session instance;
    private int userId;
    private int memberId;
    private String role;
    private String username;

    private Session() {}

    public static Session getInstance() {
        if (instance == null) instance = new Session();
        return instance;
    }

    public void login(int userId, int memberId, String role, String username) {
        this.userId = userId;
        this.memberId = memberId;
        this.role = role;
        this.username = username;
    }

    public void logout() {
        this.userId = 0;
        this.memberId = 0;
        this.role = null;
        this.username = null;
    }

    public boolean isLoggedIn() {
        return role != null;
    }

    public boolean isAdmin() {
        return "admin".equalsIgnoreCase(role);
    }

    public int getMemberId() {
        return memberId;
    }

    // --- THIS WAS MISSING ---
    public int getUserId() {
        return userId;
    }
    // ------------------------

    public String getUsername() {
        return username;
    }
}