package taskmanager;

// Our own checked exception. It is thrown when the user types an ID
// that does not exist in the task list.
public class TaskNotFoundException extends Exception {

    public TaskNotFoundException(int id) {
        super("No task found with ID " + id);
    }
}
