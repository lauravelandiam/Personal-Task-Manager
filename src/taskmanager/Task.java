package taskmanager;

// Abstract class: we never create a plain "Task" object.
// We only create its subclasses (SimpleTask, DeadlineTask).
public abstract class Task implements Saveable {

    // Static variable: shared by ALL tasks, used to give each task a unique ID
    private static int nextId = 1;

    // Encapsulation: the data is private, access it with getters
    private int id;
    private String title;
    private boolean completed;

    // Constructor for a NEW task
    public Task(String title) {
        this.id = nextId;
        nextId++;
        this.title = title;
        this.completed = false;
    }

    // Overloaded constructor for a task LOADED from the file
    public Task(int id, String title, boolean completed) {
        this.id = id;
        this.title = title;
        this.completed = completed;
        if (id >= nextId) {
            nextId = id + 1; // make sure new tasks never repeat an old ID
        }
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markAsCompleted() {
        this.completed = true;
    }

    // Abstract method
    public abstract String getType();


    protected String getExtraInfo() {
        return "-";
    }

    // Implementation of the Saveable interface
    @Override
    public String toFileLine() {
        return getType() + ";" + id + ";" + title + ";" + completed + ";" + getExtraInfo();
    }

    @Override
    public String toString() {
        String status = completed ? "[X]" : "[ ]";
        return status + " #" + id + " " + title;
    }
}