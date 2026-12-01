package unit5.rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RmiClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            CalculatorService service = (CalculatorService) registry.lookup("CalculatorService");

            System.out.println("15 + 27 = " + service.add(15, 27));
            System.out.println("10 / 4  = " + service.divide(10, 4));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
