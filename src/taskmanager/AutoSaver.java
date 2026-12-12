package taskmanager;

// Multithreading: this class can be run by a Thread because it implements Runnable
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
