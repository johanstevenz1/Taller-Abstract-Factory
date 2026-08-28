package engine;

/**
 * Concrete Product.
 * Represents the engine that belongs to the Ford family.
 */
public class FordEngine implements Engine {

    @Override
    public void start() {
        System.out.println("Ford engine started.");
    }

    @Override
    public String getSpecification() {
        return "Ford Engine - V6, 285 HP";
    }
}
