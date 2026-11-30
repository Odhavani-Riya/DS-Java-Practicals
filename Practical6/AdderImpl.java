
// PL-06 Remote object: implements the remote interface
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class AdderImpl extends UnicastRemoteObject implements Adder {
    public AdderImpl() throws RemoteException {
        super();
    }

    public int add(int a, int b) throws RemoteException {
        System.out.println("Client requested add(" + a + ", " + b + ")");
        return a + b;
    }
}
