import java.io.IOException;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws IOException {
        int port = 1545;
        Server server = new Server(port);
        server.connect();
    }
}