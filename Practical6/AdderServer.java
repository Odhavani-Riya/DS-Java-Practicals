
// PL-06 RMI Server: starts the registry and binds the remote object
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class AdderServer {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.createRegistry(1099);
        registry.rebind("AdderService", new AdderImpl());
        System.out.println("RMI Adder server is ready on port 1099...");
    }
}
