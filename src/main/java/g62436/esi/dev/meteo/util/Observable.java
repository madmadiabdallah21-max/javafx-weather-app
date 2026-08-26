package g62436.esi.dev.meteo.util;

/**
 * The {@code Observable} interface represents an object that can be observed
 * by one or more {@link Observer} instances. It allows observers to register
 * and unregister themselves in order to receive updates when the state of
 * the observable object changes.
 * <p>
 * This is a part of the observer design pattern, where an object (observable)
 * notifies its observers when there is a change in its state, without
 * needing to know who or what those observers are.
 * </p>
 */
public interface Observable {

    /**
     * Registers an observer to receive updates from the observable object.
     *
     * @param o the observer to be registered.
     */
    void register(Observer o);

    /**
     * Unregisters an observer, removing it from the list of observers.
     *
     * @param o the observer to be unregistered.
     */
    void unregister(Observer o);
}
