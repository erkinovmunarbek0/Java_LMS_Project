package model;

public class Student {
    private long id;
    private String fullName;
    private String email;

    public Student(long id, String fullName, String email) {
        setId(id);
        setFullName(fullName);
        setEmail(email);
    }

    public long getId() { return id; }
    public void setId(long id) {
        if (id <= 0) throw new IllegalArgumentException("Student ID туура эмес!");
        this.id = id;
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank())
            throw new IllegalArgumentException("Student аты бош болбошу керек!");
        this.fullName = fullName.trim();
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        if (email == null || !email.trim().toLowerCase().endsWith("@gmail.com"))
            throw new IllegalArgumentException("Student email @gmail.com менен бүтүшү керек!");
        this.email = email.trim().toLowerCase();
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", fullName='" + fullName + "', email='" + email + "'}";
    }
}
