package products;

/**
 * Concrete Product.
 * Car that belongs to the Ford family.
 */
public class FordCar implements Car {

    @Override
    public void assemble() {
        System.out.println("Ford car body assembled.");
    }

    @Override
    public String getModel() {
        return "Ford Mustang";
    }
}
