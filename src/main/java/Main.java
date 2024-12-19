import DI.DependencyInjector;
import model.Client;
import service.*;

public class Main {
    public static void main(String[] args) throws Exception {
        ClientService clientService=new ClientService();
        DependencyInjector.inject(clientService);
        clientService.getClientDAOImpl().create(new Client(1,"111","111","111","111","11",1));
    }
}
