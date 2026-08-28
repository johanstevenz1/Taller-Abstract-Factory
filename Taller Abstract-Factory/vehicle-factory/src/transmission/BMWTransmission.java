package transmission;

/**
 * Concrete Product.
 * Transmission that belongs to the BMW family.
 */
public class BMWTransmission implements Transmission {

    @Override
    public void engage() {
        System.out.println("BMW transmission engaged.");
    }

    @Override
    public String getType() {
        return "BMW Transmission - 8-Speed Steptronic";
    }
}
