package example.beans;

public interface DaoInterface<T, Id> {

    T getById(Id id);

}