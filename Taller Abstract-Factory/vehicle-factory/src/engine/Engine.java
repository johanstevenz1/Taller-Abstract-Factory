package engine;

/**
 * Abstract Product.
 * Defines the common behavior that every engine (regardless of brand)
 * must implement. The client will always work with this interface,
 * never with a concrete engine class directly.
 */
public interface Engine {

    /**
     * Starts the engine.
     */
    void start();

    /**
     * Returns a short description of the engine's specifications.
     * @return the engine specification as text
     */
    String getSpecification();
}
