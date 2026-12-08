package service;

import exception.AlreadyExistsException;
import exception.NotFoundException;
import model.Group;
import model.Lesson;

public class LessonService {
    private Lesson[] lessons;
    private int count;
    private long nextId;
    private final GroupService groupService;

    public LessonService(GroupService groupService) {
        this.groupService = groupService;
        this.lessons = new Lesson[100];
        this.count = 0;
        this.nextId = 1;
    }

    public Lesson create(String title, String description, long groupId) {
        groupService.findById(groupId);

        if (findByTitleOrNull(title) != null)
            throw new AlreadyExistsException("Мындай аталыштагы сабак бар!");
        if (count >= lessons.length)
            throw new IllegalStateException("Сабактар үчүн орун жок!");

        Lesson lesson = new Lesson(nextId, title, description, groupId);
        lessons[count] = lesson;
        count++;
        nextId++;
        return lesson;
    }

    public Lesson findByTitle(String title) {
        Lesson lesson = findByTitleOrNull(title);
        if (lesson == null)
            throw new NotFoundException("Мындай аталыштагы сабак табылган жок!");
        return lesson;
    }

    public Lesson findById(long id) {
        for (int i = 0; i < count; i++) {
            if (lessons[i].getId() == id) return lessons[i];
        }
        throw new NotFoundException("Lesson табылган жок: " + id);
    }

    public Lesson[] getByGroupName(String groupName) {
        Group group = groupService.findByName(groupName);
        int resultCount = 0;

        for (int i = 0; i < count; i++) {
            if (lessons[i].getGroupId() == group.getId()) resultCount++;
        }

        Lesson[] result = new Lesson[resultCount];
        int index = 0;

        for (int i = 0; i < count; i++) {
            if (lessons[i].getGroupId() == group.getId()) {
                result[index] = lessons[i];
                index++;
            }
        }
        return result;
    }

    public Lesson[] getAll() {
        Lesson[] result = new Lesson[count];
        for (int i = 0; i < count; i++) {
            result[i] = lessons[i];
        }
        return result;
    }

    public void deleteById(long id) {
        for (int i = 0; i < count; i++) {
            if (lessons[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    lessons[j] = lessons[j + 1];
                }
                lessons[count - 1] = null;
                count--;
                return;
            }
        }
        throw new NotFoundException("Lesson табылган жок: " + id);
    }

    public void deleteByGroupId(long groupId) {
        int i = 0;
        while (i < count) {
            if (lessons[i].getGroupId() == groupId) {
                for (int j = i; j < count - 1; j++) {
                    lessons[j] = lessons[j + 1];
                }
                lessons[count - 1] = null;
                count--;
            } else {
                i++;
            }
        }
    }

    private Lesson findByTitleOrNull(String title) {
        if (title == null) return null;

        for (int i = 0; i < count; i++) {
            if (lessons[i].getTitle().equalsIgnoreCase(title.trim())) {
                return lessons[i];
            }
        }
        return null;
    }
}
