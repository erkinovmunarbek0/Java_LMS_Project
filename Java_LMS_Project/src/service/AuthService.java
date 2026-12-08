package service;

import exception.AccountLockedException;
import exception.NotFoundException;
import model.User;

import java.time.LocalDateTime;

public class AuthService {
    private User[] users;
    private int count;
    private long nextId;

    public AuthService() {
        users = new User[10];
        count = 0;
        nextId = 1;

        // Окуу долбоору үчүн алдын ала түзүлгөн жалгыз аккаунт.
        User admin = new User(
                nextId,
                "Munar",
                "Munar@gmail.com",
                "munar123",
                "ADMIN"
        );

        users[count] = admin;
        count++;
        nextId++;
    }

    public User login(String email, String password) {
        User user = findByEmail(email);

        if (user.isBlocked()) {
            throw new AccountLockedException("Аккаунт бөгөттөлгөн!");
        }

        if (!user.getPassword().equals(password)) {
            int attempts = user.getFailedAttempts() + 1;
            user.setFailedAttempts(attempts);

            if (attempts >= 3) {
                user.setBlocked(true);
                throw new AccountLockedException(
                        "3 жолу ката сырсөз киргизилди. Аккаунт бөгөттөлдү!"
                );
            }

            throw new IllegalArgumentException(
                    "Сырсөз туура эмес. Калган аракет: " + (3 - attempts)
            );
        }

        user.setFailedAttempts(0);
        return user;
    }

    public void changePassword(String email, String oldPassword, String newPassword) {
        User user = findByEmail(email);

        if (user.isBlocked()) {
            throw new AccountLockedException("Аккаунт бөгөттөлгөн!");
        }

        if (!user.getPassword().equals(oldPassword)) {
            throw new IllegalArgumentException("Эски сырсөз туура эмес!");
        }

        user.setPassword(newPassword);
        user.setPasswordChangedAt(LocalDateTime.now());
    }

    private User findByEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email бош болбошу керек!");
        }

        String normalizedEmail = email.trim().toLowerCase();

        for (int i = 0; i < count; i++) {
            if (users[i].getEmail().equals(normalizedEmail)) {
                return users[i];
            }
        }

        throw new NotFoundException("Мындай email менен аккаунт табылган жок!");
    }
}
