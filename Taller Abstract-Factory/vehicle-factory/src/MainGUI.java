import client.VehicleClient;
import factory.BMWFactory;
import factory.FordFactory;
import factory.ToyotaFactory;
import factory.VehicleFactory;

import javax.swing.*;
import java.awt.*;

/**
 * MainGUI.
 *
 * Graphical entry point of the program (alternative to Main.java, which
 * runs on the console). This class does NOT add any new design pattern:
 * it simply lets the user pick a brand from a dropdown and then calls
 * the exact same Abstract Factory + Client code used by the console
 * version. The GUI is only responsible for reading the user's choice
 * and displaying the result; all the manufacturing logic still lives
 * in the factory and client packages.
 */
public class MainGUI extends JFrame {

    // Dropdown for the user to pick the vehicle brand
    private final JComboBox<String> brandSelector;

    // Text area where the manufactured vehicle's info is displayed
    private final JTextArea outputArea;

    public MainGUI() {
        super("AutoNova Manufacturing System");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null); // center the window on screen

        // ---- Top panel: brand selector + build button ----
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(new JLabel("Select brand:"));

        brandSelector = new JComboBox<>(new String[] { "Toyota", "BMW", "Ford" });
        topPanel.add(brandSelector);

        JButton buildButton = new JButton("Manufacture Vehicle");
        topPanel.add(buildButton);

        // ---- Center: text area showing the result ----
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(outputArea);

        // ---- Assemble the window ----
        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // When the button is clicked, build the vehicle family for the
        // selected brand using the Abstract Factory pattern.
        buildButton.addActionListener(e -> manufactureVehicle());
    }

    /**
     * Selects the correct concrete factory based on the user's choice
     * and uses the client to build and display a full vehicle family.
     * This is the same Abstract Factory logic as the console Main,
     * just triggered by a button instead of hardcoded calls.
     */
    private void manufactureVehicle() {
        String selectedBrand = (String) brandSelector.getSelectedItem();

        // The client only ever depends on the VehicleFactory interface,
        // never on the concrete factory classes below this switch.
        VehicleFactory factory;
        switch (selectedBrand) {
            case "Toyota":
                factory = new ToyotaFactory();
                break;
            case "BMW":
                factory = new BMWFactory();
                break;
            case "Ford":
                factory = new FordFactory();
                break;
            default:
                outputArea.setText("Unknown brand selected.");
                return;
        }

        VehicleClient client = new VehicleClient(factory);
        client.buildVehicle(); // still prints assembly steps to the console

        StringBuilder result = new StringBuilder();
        result.append("=== ").append(selectedBrand).append(" vehicle manufactured ===\n\n");
        result.append(client.getVehicleInfoText());

        outputArea.setText(result.toString());
    }

    public static void main(String[] args) {
        // Run the GUI on Swing's event dispatch thread, as recommended
        // for any Swing application.
        SwingUtilities.invokeLater(() -> {
            MainGUI gui = new MainGUI();
            gui.setVisible(true);
        });
    }
}
