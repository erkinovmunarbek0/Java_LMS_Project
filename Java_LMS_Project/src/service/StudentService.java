package service;

import exception.AlreadyExistsException;
import exception.NotFoundException;
import model.Group;
import model.Student;

public class StudentService {
    private final GroupService groupService;
    private long nextId;

    public StudentService(GroupService groupService) {
        this.groupService = groupService;
        this.nextId = 1;
    }

    public Student add(long groupId, String fullName, String email) {
        Group group = groupService.findById(groupId);
        if (findByEmailOrNull(email) != null)
            throw new AlreadyExistsException("Бул студенттин email дареги мурда кошулган!");

        Student student = new Student(nextId, fullName, email);
        group.addStudent(student);
        nextId++;
        return student;
    }

    public void update(String oldEmail, String newFullName, String newEmail) {
        Student student = findByEmail(oldEmail);
        Student duplicate = findByEmailOrNull(newEmail);

        if (duplicate != null && duplicate.getId() != student.getId())
            throw new AlreadyExistsException("Бул email башка студентте бар!");

        student.setFullName(newFullName);
        student.setEmail(newEmail);
    }

    public Student findByName(String fullName) {
        if (fullName == null || fullName.isBlank())
            throw new IllegalArgumentException("Студенттин аты бош болбошу керек!");

        Group[] groups = groupService.getAll();
        for (int i = 0; i < groups.length; i++) {
            Student[] students = groups[i].getStudents();
            for (int j = 0; j < students.length; j++) {
                if (students[j].getFullName().equalsIgnoreCase(fullName.trim())) {
                    return students[j];
                }
            }
        }
        throw new NotFoundException("Мындай аттагы студент табылган жок!");
    }

    public Student[] getByGroupName(String groupName) {
        Group group = groupService.findByName(groupName);
        return group.getStudents();
    }

    // Сабак белгилүү бир группага тиешелүү болгондуктан,
    // ошол сабактын группасындагы студенттерди кайтарат.
    public Student[] getByLessonName(String lessonName, LessonService lessonService) {
        model.Lesson lesson = lessonService.findByTitle(lessonName);
        Group group = groupService.findById(lesson.getGroupId());
        return group.getStudents();
    }

    public void deleteByEmail(String email) {
        Group[] groups = groupService.getAll();

        for (int i = 0; i < groups.length; i++) {
            Student[] students = groups[i].getStudents();
            for (int j = 0; j < students.length; j++) {
                if (students[j].getEmail().equalsIgnoreCase(email.trim())) {
                    groups[i].removeStudent(students[j].getId());
                    return;
                }
            }
        }

        throw new NotFoundException("Мындай email менен студент табылган жок!");
    }

    public Student findByEmail(String email) {
        Student student = findByEmailOrNull(email);
        if (student == null)
            throw new NotFoundException("Студент табылган жок: " + email);
        return student;
    }

    private Student findByEmailOrNull(String email) {
        if (email == null) return null;
        Group[] groups = groupService.getAll();

        for (int i = 0; i < groups.length; i++) {
            Student[] students = groups[i].getStudents();
            for (int j = 0; j < students.length; j++) {
                if (students[j].getEmail().equalsIgnoreCase(email.trim())) {
                    return students[j];
                }
            }
        }
        return null;
    }
}
