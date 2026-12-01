package unit5.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface CalculatorService extends Remote {
    int add(int a, int b) throws RemoteException;
    double divide(double a, double b) throws RemoteException;
}
