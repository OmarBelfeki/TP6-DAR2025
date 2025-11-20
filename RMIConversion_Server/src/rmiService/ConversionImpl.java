package rmiService;

import java.rmi.RemoteException;
import java.text.DecimalFormat;

public class ConversionImpl implements IConversion  {
    private static final double TAUX = 3.20;

    public ConversionImpl() throws RemoteException{
        super();
    }

    @Override
    public double convertirMontant(double mt) throws RemoteException {
        double result = mt * TAUX;
        DecimalFormat df = new DecimalFormat("#.##");
        return Double.parseDouble(df.format(result));
    }
}
