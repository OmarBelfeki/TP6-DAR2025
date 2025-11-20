package rmiServer;

import rmiService.ConversionImpl;
import rmiService.IConversion;

import java.rmi.AlreadyBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ConversionServer {
    public static void main(String[] args){
        try{
            Registry registry = LocateRegistry.createRegistry(1099);
            System.out.println("RMI registry demarree on 1099");

            IConversion conversion = new ConversionImpl();

            String nom_server = "ConversionService";

            registry.bind(nom_server, conversion);
            System.out.println("Service" + nom_server);

        }catch (RemoteException | AlreadyBoundException e){
            System.out.println(e);
        }

    }
}
