
// PL-06 Remote interface: methods a client can call on the server
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Adder extends Remote {
    int add(int a, int b) throws RemoteException;
}
