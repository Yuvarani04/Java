import java.rmi.registry.Registry;
import java.rmi.registry.LocateRegistry;

public class Server {

    public static void main(String args[]) {

        try {

            ImplExample obj = new ImplExample();

            Registry registry = LocateRegistry.createRegistry(1099);

            registry.rebind("Hello", obj);

            System.out.println("Server ready");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}