public interface SearchObserver<T> {

    
void notifyComparison(T current, T target, int index);
    void notifyFound(T element, int index);
    void notifyNotFound(T target);
}