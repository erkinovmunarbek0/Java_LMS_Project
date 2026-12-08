package service;

import exception.AlreadyExistsException;
import exception.NotFoundException;
import model.Group;

public class GroupService {
    private Group[] groups;
    private int count;
    private long nextId;

    public GroupService() {
        groups = new Group[100];
        count = 0;
        nextId = 1;
    }

    public Group create(String name, String description) {
        if (findByNameOrNull(name) != null)
            throw new AlreadyExistsException("Мындай аталыштагы группа бар!");
        if (count >= groups.length)
            throw new IllegalStateException("Группалар үчүн орун жок!");

        Group group = new Group(nextId, name, description);
        groups[count] = group;
        count++;
        nextId++;
        return group;
    }

    public Group findByName(String name) {
        Group group = findByNameOrNull(name);
        if (group == null)
            throw new NotFoundException("Мындай аталыштагы группа табылган жок!");
        return group;
    }

    public Group findById(long id) {
        for (int i = 0; i < count; i++) {
            if (groups[i].getId() == id) return groups[i];
        }
        throw new NotFoundException("Group табылган жок: " + id);
    }

    public void updateName(String oldName, String newName) {
        Group group = findByName(oldName);
        Group duplicate = findByNameOrNull(newName);

        if (duplicate != null && duplicate.getId() != group.getId())
            throw new AlreadyExistsException("Мындай аталыштагы группа бар!");

        group.setName(newName);
    }

    public Group[] getAll() {
        Group[] result = new Group[count];
        for (int i = 0; i < count; i++) {
            result[i] = groups[i];
        }
        return result;
    }

    public void deleteByName(String name) {
        Group group = findByName(name);
        deleteById(group.getId());
    }

    public void deleteById(long id) {
        for (int i = 0; i < count; i++) {
            if (groups[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    groups[j] = groups[j + 1];
                }
                groups[count - 1] = null;
                count--;
                return;
            }
        }
        throw new NotFoundException("Group табылган жок: " + id);
    }

    private Group findByNameOrNull(String name) {
        if (name == null) return null;

        String normalized = name.trim();
        for (int i = 0; i < count; i++) {
            if (groups[i].getName().equalsIgnoreCase(normalized)) {
                return groups[i];
            }
        }
        return null;
    }
}
