package se.Lexicon.model;

import java.util.Objects;

public class AppUser {

    private String username;
    private String password; // DO NOT include in toString/equals/hashCode
    private AppRole role;

    public AppUser(String username, String password, AppRole role) {
        if (username == null || username.isEmpty()) throw new IllegalArgumentException("username required");
        if (password == null) throw new IllegalArgumentException("password required");
        if (role == null) throw new IllegalArgumentException("role required");
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) {
        if (username == null || username.isEmpty()) throw new IllegalArgumentException("username required");
        this.username = username;
    }

    public String getPassword() { return password; }
    public void setPassword(String password) {
        if (password == null) throw new IllegalArgumentException("password required");
        this.password = password;
    }

    public AppRole getRole() { return role; }
    public void setRole(AppRole role) {
        if (role == null) throw new IllegalArgumentException("role required");
        this.role = role;
    }

    @Override
    public String toString() {
        return "AppUser{username='" + username + "', role=" + role + "}";
    }

    // equals/hashCode exclude password
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AppUser)) return false;
        AppUser appUser = (AppUser) o;
        return Objects.equals(username, appUser.username) &&
                role == appUser.role;
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, role);
    }


}
