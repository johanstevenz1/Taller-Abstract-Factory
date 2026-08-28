package products;

/**
 * Concrete Product.
 * Car that belongs to the Toyota family.
 */
public class ToyotaCar implements Car {

    @Override
    public void assemble() {
        System.out.println("Toyota car body assembled.");
    }

    @Override
    public String getModel() {
        return "Toyota Corolla";
    }
}
