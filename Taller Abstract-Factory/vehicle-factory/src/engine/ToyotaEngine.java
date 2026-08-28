package engine;

/**
 * Concrete Product.
 * Represents the engine that belongs to the Toyota family.
 */
public class ToyotaEngine implements Engine {

    // @Override works here because "start" exists with the exact same
    // signature (no parameters, returns void) in the Engine interface.
    @Override
    public void start() {
        System.out.println("Toyota engine started.");
    }

    @Override
    public String getSpecification() {
        return "Toyota Engine - 4 cylinders, 132 HP";
    }
}
