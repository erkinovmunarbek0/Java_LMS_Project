package model;

import java.time.LocalDateTime;

public class User {
    private long id;
    private String fullName;
    private String email;
    private String password;
    private String role;
    private int failedAttempts;
    private boolean blocked;
    private LocalDateTime passwordChangedAt;

    public User(long id, String fullName, String email, String password, String role) {
        setId(id);
        setFullName(fullName);
        setEmail(email);
        setPassword(password);
        setRole(role);
        this.failedAttempts = 0;
        this.blocked = false;
        this.passwordChangedAt = LocalDateTime.now();
    }

    public long getId() { return id; }

    public void setId(long id) {
        if (id <= 0) throw new IllegalArgumentException("ID туура эмес!");
        this.id = id;
    }

    public String getFullName() { return fullName; }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank())
            throw new IllegalArgumentException("Аты-жөнү бош болбошу керек!");
        this.fullName = fullName.trim();
    }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        if (email == null || !email.trim().toLowerCase().endsWith("@gmail.com"))
            throw new IllegalArgumentException("Email @gmail.com менен бүтүшү керек!");
        this.email = email.trim().toLowerCase();
    }

    public String getPassword() { return password; }

    public void setPassword(String password) {
        if (password == null || password.isBlank() || password.length() < 6)
            throw new IllegalArgumentException("Сырсөз кеминде 6 символ болушу керек!");
        this.password = password;
    }

    public String getRole() { return role; }

    public void setRole(String role) {
        if (role == null || role.isBlank())
            throw new IllegalArgumentException("Role бош болбошу керек!");
        this.role = role.trim().toUpperCase();
    }

    public int getFailedAttempts() { return failedAttempts; }

    public void setFailedAttempts(int failedAttempts) {
        if (failedAttempts < 0)
            throw new IllegalArgumentException("Аракеттердин саны терс болбошу керек!");
        this.failedAttempts = failedAttempts;
    }

    public boolean isBlocked() { return blocked; }
    public void setBlocked(boolean blocked) { this.blocked = blocked; }

    public LocalDateTime getPasswordChangedAt() {
        return passwordChangedAt;
    }

    public void setPasswordChangedAt(LocalDateTime passwordChangedAt) {
        if (passwordChangedAt == null)
            throw new IllegalArgumentException("Өзгөргөн убакыт бош болбошу керек!");
        this.passwordChangedAt = passwordChangedAt;
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", fullName='" + fullName + "', email='" + email
                + "', role='" + role + "', failedAttempts=" + failedAttempts
                + ", blocked=" + blocked + "}";
    }
}
