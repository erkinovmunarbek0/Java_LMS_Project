package main;

import exception.AccountLockedException;
import model.Group;
import model.Lesson;
import model.Student;
import model.User;
import service.AuthService;
import service.GroupService;
import service.LessonService;
import service.StudentService;
import util.GreetingUtil;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    private static final AuthService authService = new AuthService();
    private static final GroupService groupService = new GroupService();
    private static final StudentService studentService = new StudentService(groupService);
    private static final LessonService lessonService = new LessonService(groupService);

    public static void main(String[] args) {
        while (true) {
            System.out.println();
            System.out.println(GreetingUtil.getGreeting());
            System.out.println("================ LMS ================");
            System.out.println("1. SIGN IN");
            System.out.println("2. CHANGE PASSWORD");
            System.out.println("0. EXIT");
            System.out.println("=====================================");

            int choice = readInt("Command: ");

            try {
                switch (choice) {
                    case 1 -> {
                        User user = login();
                        if (user != null) userMenu();
                    }
                    case 2 -> changePassword();
                    case 0 -> {
                        System.out.println("Программа жабылды. Саламатта калыңыз!");
                        return;
                    }
                    default -> System.out.println("Туура эмес тандоо!");
                }
            } catch (RuntimeException e) {
                System.out.println("Ката: " + e.getMessage());
            }
        }
    }

    private static User login() {
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();

        try {
            User user = authService.login(email, password);
            System.out.println("Кош келиңиз, " + user.getFullName() + "!");
            return user;
        } catch (AccountLockedException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    private static void changePassword() {
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Эски сырсөз: ");
        String oldPassword = sc.nextLine();
        System.out.print("Жаңы сырсөз: ");
        String newPassword = sc.nextLine();

        authService.changePassword(email, oldPassword, newPassword);

        LocalDateTime changedAt = LocalDateTime.now();
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

        System.out.println("Сырсөз ийгиликтүү өзгөртүлдү!");
        System.out.println("Өзгөргөн убакыт: " + changedAt.format(formatter));
    }

    private static void userMenu() {
        while (true) {
            System.out.println();
            System.out.println("================ LMS ================");
            System.out.println("----- GROUP -----");
            System.out.println("1. ADD GROUP                    - Группа кошуу");
            System.out.println("2. GET GROUP BY NAME            - Группаны аты менен табуу");
            System.out.println("3. UPDATE GROUP NAME            - Группанын атын өзгөртүү");
            System.out.println("4. GET ALL GROUPS               - Бардык группалар");
            System.out.println("5. DELETE GROUP BY NAME         - Группаны өчүрүү");
            System.out.println("----- STUDENT -----");
            System.out.println("6. ADD STUDENT TO GROUP         - Группага студент кошуу");
            System.out.println("7. UPDATE STUDENT               - Студентти өзгөртүү");
            System.out.println("8. FIND STUDENT BY NAME         - Студентти аты менен табуу");
            System.out.println("9. GET STUDENTS BY GROUP NAME   - Группанын студенттери");
            System.out.println("10. GET STUDENTS BY LESSON NAME - Сабак боюнча студенттер");
            System.out.println("11. DELETE STUDENT BY EMAIL     - Студентти email менен өчүрүү");
            System.out.println("----- LESSON -----");
            System.out.println("12. ADD LESSON TO GROUP         - Группага сабак кошуу");
            System.out.println("13. GET LESSON BY NAME          - Сабакты аты менен табуу");
            System.out.println("14. GET LESSONS BY GROUP NAME   - Группанын сабактары");
            System.out.println("15. DELETE LESSON BY ID         - Сабакты ID менен өчүрүү");
            System.out.println("-------------------------------------");
            System.out.println("0. LOG OUT                      - Системадан чыгуу");
            System.out.println("=====================================");

            int choice = readInt("Command (Буйрук): ");

            try {
                switch (choice) {
                    case 1 -> addGroup();
                    case 2 -> getGroupByName();
                    case 3 -> updateGroupName();
                    case 4 -> getAllGroups();
                    case 5 -> deleteGroupByName();
                    case 6 -> addStudentToGroup();
                    case 7 -> updateStudent();
                    case 8 -> findStudentByName();
                    case 9 -> getStudentsByGroupName();
                    case 10 -> getStudentsByLessonName();
                    case 11 -> deleteStudentByEmail();
                    case 12 -> addLessonToGroup();
                    case 13 -> getLessonByName();
                    case 14 -> getLessonsByGroupName();
                    case 15 -> deleteLessonById();
                    case 0 -> {
                        System.out.println("Системадан чыктыңыз.");
                        return;
                    }
                    default -> System.out.println("Туура эмес тандоо!");
                }
            } catch (RuntimeException e) {
                System.out.println("Ката: " + e.getMessage());
            }

            if (choice != 0) {
                System.out.println();
            }
        }
    }

    // GROUP: 1
    private static void addGroup() {
        System.out.print("Group name: ");
        String name = sc.nextLine();
        System.out.print("Description: ");
        String description = sc.nextLine();

        Group group = groupService.create(name, description);
        System.out.println("Группа кошулду: " + group);
    }

    // GROUP: 2
    private static void getGroupByName() {
        System.out.print("Group name: ");
        String name = sc.nextLine();
        System.out.println(groupService.findByName(name));
    }

    // GROUP: 3
    private static void updateGroupName() {
        System.out.print("Учурдагы group name: ");
        String oldName = sc.nextLine();
        System.out.print("Жаңы group name: ");
        String newName = sc.nextLine();

        groupService.updateName(oldName, newName);
        System.out.println("Группанын аты өзгөртүлдү!");
    }

    // GROUP: 4
    private static void getAllGroups() {
        Group[] groups = groupService.getAll();

        if (groups.length == 0) {
            System.out.println("Азырынча группа жок.");
            return;
        }

        for (int i = 0; i < groups.length; i++) {
            System.out.println(groups[i]);
        }
    }

    // GROUP: 5
    private static void deleteGroupByName() {
        System.out.print("Өчүрүлө турган group name: ");
        String name = sc.nextLine();

        Group group = groupService.findByName(name);
        lessonService.deleteByGroupId(group.getId());
        groupService.deleteById(group.getId());

        System.out.println("Группа жана ага тиешелүү сабактар өчүрүлдү.");
    }

    // STUDENT: 6
    private static void addStudentToGroup() {
        System.out.print("Group name: ");
        String groupName = sc.nextLine();
        Group group = groupService.findByName(groupName);

        System.out.print("Student full name: ");
        String fullName = sc.nextLine();
        System.out.print("Student email: ");
        String email = sc.nextLine();

        Student student = studentService.add(group.getId(), fullName, email);
        System.out.println("Студент группага кошулду: " + student);
    }

    // STUDENT: 7
    private static void updateStudent() {
        System.out.print("Учурдагы student email: ");
        String oldEmail = sc.nextLine();
        System.out.print("Жаңы full name: ");
        String fullName = sc.nextLine();
        System.out.print("Жаңы email: ");
        String newEmail = sc.nextLine();

        studentService.update(oldEmail, fullName, newEmail);
        System.out.println("Студенттин маалыматы өзгөртүлдү!");
    }

    // STUDENT: 8
    private static void findStudentByName() {
        System.out.print("Student full name: ");
        String name = sc.nextLine();
        System.out.println(studentService.findByName(name));
    }

    // STUDENT: 9
    private static void getStudentsByGroupName() {
        System.out.print("Group name: ");
        String groupName = sc.nextLine();
        Student[] students = studentService.getByGroupName(groupName);
        printStudents(students);
    }

    // STUDENT: 10
    private static void getStudentsByLessonName() {
        System.out.print("Lesson name: ");
        String lessonName = sc.nextLine();
        Student[] students =
                studentService.getByLessonName(lessonName, lessonService);
        printStudents(students);
    }

    // STUDENT: 11
    private static void deleteStudentByEmail() {
        System.out.print("Student email: ");
        String email = sc.nextLine();
        studentService.deleteByEmail(email);
        System.out.println("Студент өчүрүлдү!");
    }

    // LESSON: 12
    private static void addLessonToGroup() {
        System.out.print("Group name: ");
        String groupName = sc.nextLine();
        Group group = groupService.findByName(groupName);

        System.out.print("Lesson title: ");
        String title = sc.nextLine();
        System.out.print("Description: ");
        String description = sc.nextLine();

        Lesson lesson = lessonService.create(title, description, group.getId());
        System.out.println("Сабак группага кошулду: " + lesson);
    }

    // LESSON: 13
    private static void getLessonByName() {
        System.out.print("Lesson name: ");
        String title = sc.nextLine();
        System.out.println(lessonService.findByTitle(title));
    }

    // LESSON: 14
    private static void getLessonsByGroupName() {
        System.out.print("Group name: ");
        String groupName = sc.nextLine();
        Lesson[] lessons = lessonService.getByGroupName(groupName);

        if (lessons.length == 0) {
            System.out.println("Бул группада сабак жок.");
            return;
        }

        for (int i = 0; i < lessons.length; i++) {
            System.out.println(lessons[i]);
        }
    }

    // LESSON: 15
    private static void deleteLessonById() {
        long id = readLong("Lesson ID: ");
        lessonService.deleteById(id);
        System.out.println("Сабак өчүрүлдү!");
    }

    private static void printStudents(Student[] students) {
        if (students.length == 0) {
            System.out.println("Студенттер табылган жок.");
            return;
        }

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Бүтүн сан киргизиңиз!");
            }
        }
    }

    private static long readLong(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Long.parseLong(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("ID сан болушу керек!");
            }
        }
    }
}
