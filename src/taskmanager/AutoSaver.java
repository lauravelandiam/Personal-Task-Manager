package taskmanager;


public class AutoSaver implements Runnable {

    private TaskManager manager;

    public AutoSaver(TaskManager manager) {
        this.manager = manager;
    }

    @Override
    public void run() {
        manager.saveToFile();
        System.out.println("Tasks saved to file.");
    }
}
