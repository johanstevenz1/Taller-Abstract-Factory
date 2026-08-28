package factory;

import products.Car;
import products.ToyotaCar;
import engine.Engine;
import engine.ToyotaEngine;
import transmission.Transmission;
import transmission.ToyotaTransmission;

/**
 * Concrete Factory.
 * Creates the full family of Toyota products (Car, Engine, Transmission).
 * This is the ONLY class in the project that knows about the concrete
 * Toyota classes; the client only sees them through their interfaces.
 */
public class ToyotaFactory implements VehicleFactory {

    @Override
    public Car createCar() {
        return new ToyotaCar();
    }

    @Override
    public Engine createEngine() {
        return new ToyotaEngine();
    }

    @Override
    public Transmission createTransmission() {
        return new ToyotaTransmission();
    }
}
