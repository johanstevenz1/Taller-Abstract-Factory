package engine;

/**
 * Concrete Product.
 * Represents the engine that belongs to the BMW family.
 */
public class BMWEngine implements Engine {

    @Override
    public void start() {
        System.out.println("BMW engine started.");
    }

    @Override
    public String getSpecification() {
        return "BMW Engine - 6 cylinders, 255 HP";
    }
}
