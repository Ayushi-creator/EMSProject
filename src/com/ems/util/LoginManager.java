package com.ems.util;

import com.ems.model.User;

import java.util.HashMap;
import java.util.Map;

public class LoginManager {

    private static Map<String, User> users = new HashMap<>();
    private static User currentUser = null;

    private static Map<String, Integer> attemptsMap = new HashMap<>();

    private static final int MAX_ATTEMPT = 3;

    static {

        users.put("admin",
                new User("admin", "admin123", "ADMIN"));

        users.put("user",
                new User("user", "user123", "USER"));
    }

    public static boolean isLogin(String username, String password) {

        int attempts;

        if (attemptsMap.containsKey(username)) {
            attempts = attemptsMap.get(username);
        } else {
            attempts = 0;
        }

        if (attempts >= MAX_ATTEMPT) {
            System.out.println("Account Blocked for user: " + username);
            return false;
        }

        User user = users.get(username);

        if (user != null &&
                user.getPassword().equals(password)) {

            currentUser = user;

            attemptsMap.put(username, 0);

            return true;
        }

        attempts++;

        attemptsMap.put(username, attempts);

        System.out.println("Invalid Login! Attempts Left: "
                + (MAX_ATTEMPT - attempts));

        return false;
    }

    public static boolean isBlocked(String username) {

        int attempts;

        if (attemptsMap.containsKey(username)) {
            attempts = attemptsMap.get(username);
        } else {
            attempts = 0;
        }

        return attempts >= MAX_ATTEMPT;
    }

    public static void logout() {
        currentUser = null;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    public static boolean isAdmin() {
        return currentUser != null &&
                "ADMIN".equals(currentUser.getRole());
    }

    public static void registerUser(String username, String password) {

        if (!users.containsKey(username)) {

            users.put(username,
                    new User(username, password, "USER"));

            System.out.println("Login account created for: " + username);
        }
    }
    public static void registerAdmin(String username, String password) {

        if (!users.containsKey(username)) {

            users.put(username,
                    new User(username, password, "ADMIN"));

            System.out.println("Admin account created: " + username);
        } else {
            System.out.println("Username already exists!");
        }
    }


}
