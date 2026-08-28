package factory;

import products.Car;
import engine.Engine;
import transmission.Transmission;

/**
 * Abstract Factory.
 *
 * Declares a set of methods for creating each abstract product
 * (Car, Engine, Transmission). Every concrete factory (Toyota, BMW, Ford)
 * must implement these methods to build its own compatible family
 * of products, WITHOUT the client ever knowing the concrete classes.
 */
public interface VehicleFactory {

    /**
     * Creates a car that belongs to a specific brand family.
     * @return a new Car instance
     */
    Car createCar();

    /**
     * Creates an engine that belongs to a specific brand family.
     * @return a new Engine instance
     */
    Engine createEngine();

    /**
     * Creates a transmission that belongs to a specific brand family.
     * @return a new Transmission instance
     */
    Transmission createTransmission();
}
