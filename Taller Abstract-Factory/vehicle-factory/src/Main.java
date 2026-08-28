import factory.VehicleFactory;
import factory.ToyotaFactory;
import factory.BMWFactory;
import factory.FordFactory;
import client.VehicleClient;

/**
 * Main.
 *
 * Entry point of the program. Demonstrates the Abstract Factory pattern
 * by letting the "user" pick a brand and then manufacturing a complete,
 * compatible family of vehicle components (Car + Engine + Transmission)
 * for that brand, without the client code ever knowing the concrete
 * product classes.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== AutoNova Manufacturing System ===\n");

        // ---- Manufacture a Toyota vehicle family ----
        System.out.println("Selected brand: TOYOTA");
        VehicleFactory toyotaFactory = new ToyotaFactory();
        VehicleClient toyotaClient = new VehicleClient(toyotaFactory);
        toyotaClient.buildVehicle();
        toyotaClient.showVehicleInfo();

        System.out.println();

        // ---- Manufacture a BMW vehicle family ----
        System.out.println("Selected brand: BMW");
        VehicleFactory bmwFactory = new BMWFactory();
        VehicleClient bmwClient = new VehicleClient(bmwFactory);
        bmwClient.buildVehicle();
        bmwClient.showVehicleInfo();

        System.out.println();

        // ---- Manufacture a Ford vehicle family ----
        System.out.println("Selected brand: FORD");
        VehicleFactory fordFactory = new FordFactory();
        VehicleClient fordClient = new VehicleClient(fordFactory);
        fordClient.buildVehicle();
        fordClient.showVehicleInfo();
    }
}
