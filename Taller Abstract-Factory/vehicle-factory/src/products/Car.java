package products;

/**
 * Abstract Product.
 * Defines the common behavior every car must implement,
 * regardless of the brand family it belongs to.
 */
public interface Car {

    /**
     * Assembles the car body.
     */
    void assemble();

    /**
     * Returns the model name of the car.
     * @return the car model as text
     */
    String getModel();
}
