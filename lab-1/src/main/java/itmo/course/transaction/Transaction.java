package itmo.course.transaction;

public interface Transaction {
    void execute();

    void undo();

    boolean isExecuted();

    boolean isCancelled();
}