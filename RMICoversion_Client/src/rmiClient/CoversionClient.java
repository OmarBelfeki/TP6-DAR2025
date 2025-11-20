package rmiClient;


import rmiService.IConversion;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CoversionClient {
    public static void main(String[] args) {
        try {
            Registry register = LocateRegistry.getRegistry("localhost", 1099);
            System.out.println("Connected to RMI registry");

            IConversion service = (IConversion) register.lookup("ConversionService");
            System.out.println("Remote object found.");

            double amount = 500;
            double result = service.convertirMontant(amount);

            System.out.println(amount + " EUR = " + result + "Dinars");


        }catch (Exception E){
            System.out.println(E);
        }
    }
}
