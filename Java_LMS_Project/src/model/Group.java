package model;

public class Group {
    private long id;
    private String name;
    private String description;
    private Student[] students;
    private int count;

    public Group(long id, String name, String description) {
        setId(id);
        setName(name);
        setDescription(description);
        this.students = new Student[100];
        this.count = 0;
    }

    public long getId() { return id; }

    public void setId(long id) {
        if (id <= 0) throw new IllegalArgumentException("Group ID туура эмес!");
        this.id = id;
    }

    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Group аты бош болбошу керек!");
        this.name = name.trim();
    }

    public String getDescription() { return description; }

    public void setDescription(String description) {
        if (description == null)
            throw new IllegalArgumentException("Description null болбошу керек!");
        this.description = description.trim();
    }

    public Student[] getStudents() {
        Student[] result = new Student[count];
        for (int i = 0; i < count; i++) {
            result[i] = students[i];
        }
        return result;
    }

    public int getCount() { return count; }

    public void addStudent(Student student) {
        if (student == null) throw new IllegalArgumentException("Student null!");
        if (count >= students.length)
            throw new IllegalStateException("Group толуп калды!");
        students[count] = student;
        count++;
    }

    public Student removeStudent(long studentId) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == studentId) {
                Student removed = students[i];
                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }
                students[count - 1] = null;
                count--;
                return removed;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("Group{id=").append(id)
                .append(", name='").append(name)
                .append("', description='").append(description)
                .append("', students=[");

        for (int i = 0; i < count; i++) {
            result.append(students[i]);
            if (i < count - 1) result.append(", ");
        }

        result.append("]}");
        return result.toString();
    }
}
