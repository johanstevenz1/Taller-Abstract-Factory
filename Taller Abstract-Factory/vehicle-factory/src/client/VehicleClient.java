package client;

import factory.VehicleFactory;
import products.Car;
import engine.Engine;
import transmission.Transmission;

/**
 * Client.
 *
 * Uses a VehicleFactory to build a complete, compatible family of
 * vehicle components. Notice that VehicleClient NEVER imports or
 * references any concrete class (ToyotaCar, BMWEngine, etc.).
 * It only depends on the abstract factory and the abstract products.
 * This is the whole point of the Abstract Factory pattern.
 */
public class VehicleClient {

    private final Car car;
    private final Engine engine;
    private final Transmission transmission;

    /**
     * Builds a full vehicle family using the given factory.
     * @param factory the concrete factory chosen by the user (Toyota, BMW or Ford)
     */
    public VehicleClient(VehicleFactory factory) {
        this.car = factory.createCar();
        this.engine = factory.createEngine();
        this.transmission = factory.createTransmission();
    }

    /**
     * Assembles the vehicle and prints information about
     * each component that was created.
     */
    public void buildVehicle() {
        car.assemble();
        engine.start();
        transmission.engage();
    }

    /**
     * Displays the specifications of the manufactured vehicle
     * (used by the console version, Main.java).
     */
    public void showVehicleInfo() {
        System.out.println("Car model: " + car.getModel());
        System.out.println("Engine: " + engine.getSpecification());
        System.out.println("Transmission: " + transmission.getType());
    }

    /**
     * Returns the specifications of the manufactured vehicle as a String
     * (used by the graphical version, MainGUI.java, to display the
     * result inside a text area instead of the console).
     */
    public String getVehicleInfoText() {
        return "Car model: " + car.getModel() + "\n"
                + "Engine: " + engine.getSpecification() + "\n"
                + "Transmission: " + transmission.getType() + "\n";
    }
}
