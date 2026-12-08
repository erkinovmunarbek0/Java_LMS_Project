package model;

public class Lesson {
    private long id;
    private String title;
    private String description;
    private long groupId;

    public Lesson(long id, String title, String description, long groupId) {
        setId(id);
        setTitle(title);
        setDescription(description);
        setGroupId(groupId);
    }

    public long getId() { return id; }
    public void setId(long id) {
        if (id <= 0) throw new IllegalArgumentException("Lesson ID туура эмес!");
        this.id = id;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Сабактын аталышы бош!");
        this.title = title.trim();
    }

    public String getDescription() { return description; }
    public void setDescription(String description) {
        if (description == null) throw new IllegalArgumentException("Description null болбошу керек!");
        this.description = description.trim();
    }

    public long getGroupId() { return groupId; }
    public void setGroupId(long groupId) {
        if (groupId <= 0) throw new IllegalArgumentException("Group ID туура эмес!");
        this.groupId = groupId;
    }

    @Override
    public String toString() {
        return "Lesson{id=" + id + ", title='" + title + "', description='" + description
                + "', groupId=" + groupId + "}";
    }
}
