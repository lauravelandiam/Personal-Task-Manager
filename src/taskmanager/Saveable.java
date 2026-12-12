package taskmanager;

// Interface: any class that implements it must be able to
// convert itself into one line of text for the file.
public interface Saveable {
    String toFileLine();
}