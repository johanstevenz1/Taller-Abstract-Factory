package transmission;

/**
 * Concrete Product.
 * Transmission that belongs to the Ford family.
 */
public class FordTransmission implements Transmission {

    @Override
    public void engage() {
        System.out.println("Ford transmission engaged.");
    }

    @Override
    public String getType() {
        return "Ford Transmission - 10-Speed Automatic";
    }
}
