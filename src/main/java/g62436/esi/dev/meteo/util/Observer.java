package g62436.esi.dev.meteo.util;

/**
 * The {@code Observer} interface is used by objects that want to receive
 * notifications or updates from an {@link Observable} object. Implementations
 * of this interface are notified when the state of an observable object changes.
 * <p>
 * This is part of the observer design pattern, where an object (observable)
 * maintains a list of observers and notifies them whenever a change occurs.
 * </p>
 */
public interface Observer {

    /**
     * Updates the observer with new data or state changes from the observable.
     *
     * @param param the new data or updated state provided by the observable.
     */
    void update(Object param);
}
