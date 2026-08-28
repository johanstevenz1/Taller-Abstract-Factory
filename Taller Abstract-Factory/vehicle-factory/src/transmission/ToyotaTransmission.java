package transmission;

/**
 * Concrete Product.
 * Transmission that belongs to the Toyota family.
 */
public class ToyotaTransmission implements Transmission {

    @Override
    public void engage() {
        System.out.println("Toyota transmission engaged.");
    }

    @Override
    public String getType() {
        return "Toyota Transmission - CVT Automatic";
    }
}
