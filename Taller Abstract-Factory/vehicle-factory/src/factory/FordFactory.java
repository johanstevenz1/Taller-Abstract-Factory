package factory;

import products.Car;
import products.FordCar;
import engine.Engine;
import engine.FordEngine;
import transmission.Transmission;
import transmission.FordTransmission;

/**
 * Concrete Factory.
 * Creates the full family of Ford products (Car, Engine, Transmission).
 */
public class FordFactory implements VehicleFactory {

    @Override
    public Car createCar() {
        return new FordCar();
    }

    @Override
    public Engine createEngine() {
        return new FordEngine();
    }

    @Override
    public Transmission createTransmission() {
        return new FordTransmission();
    }
}
