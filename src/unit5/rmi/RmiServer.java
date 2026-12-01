package unit5.rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RmiServer {
    public static void main(String[] args) {
        try {
            int port = 1099;
            Registry registry = LocateRegistry.createRegistry(port);
            CalculatorService service = new CalculatorServiceImpl();
            registry.rebind("CalculatorService", service);
            System.out.println("RMI CalculatorService bound on port " + port + "...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
