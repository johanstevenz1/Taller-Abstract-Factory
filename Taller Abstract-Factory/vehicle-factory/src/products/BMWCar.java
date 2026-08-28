package products;

/**
 * Concrete Product.
 * Car that belongs to the BMW family.
 */
public class BMWCar implements Car {

    @Override
    public void assemble() {
        System.out.println("BMW car body assembled.");
    }

    @Override
    public String getModel() {
        return "BMW Series 3";
    }
}
