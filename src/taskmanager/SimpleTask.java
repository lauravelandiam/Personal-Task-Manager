package taskmanager;

// Inheritance: SimpleTask "is a" Task
public class SimpleTask extends Task {

    public SimpleTask(String title) {
        super(title);
    }

    public SimpleTask(int id, String title, boolean completed) {
        super(id, title, completed);
    }

    @Override
    public String getType() {
        return "SIMPLE";
    }
}