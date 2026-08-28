package transmission;

/**
 * Abstract Product.
 * Defines the common behavior every transmission must implement,
 * no matter which brand family it belongs to.
 */
public interface Transmission {

    /**
     * Engages the transmission so the vehicle can move.
     */
    void engage();

    /**
     * Returns the type/description of the transmission.
     * @return the transmission type as text
     */
    String getType();
}
