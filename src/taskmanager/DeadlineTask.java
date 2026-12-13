package taskmanager;


public class DeadlineTask extends Task {

    private String dueDate;

    public DeadlineTask(String title, String dueDate) {
        super(title);
        this.dueDate = dueDate;
    }

    public DeadlineTask(int id, String title, boolean completed, String dueDate) {
        super(id, title, completed);
        this.dueDate = dueDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    @Override
    public String getType() {
        return "DEADLINE";
    }

    @Override
    protected String getExtraInfo() {
        return dueDate;
    }


    @Override
    public String toString() {
        return super.toString() + " (due: " + dueDate + ")";
    }
}
