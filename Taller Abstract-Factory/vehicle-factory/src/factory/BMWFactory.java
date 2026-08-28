package factory;

import products.Car;
import products.BMWCar;
import engine.Engine;
import engine.BMWEngine;
import transmission.Transmission;
import transmission.BMWTransmission;

/**
 * Concrete Factory.
 * Creates the full family of BMW products (Car, Engine, Transmission).
 */
public class BMWFactory implements VehicleFactory {

    @Override
    public Car createCar() {
        return new BMWCar();
    }

    @Override
    public Engine createEngine() {
        return new BMWEngine();
    }

    @Override
    public Transmission createTransmission() {
        return new BMWTransmission();
    }
}
