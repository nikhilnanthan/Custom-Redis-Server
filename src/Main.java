import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws IOException {
        int port = 1545;
        Server server = new Server(port);
        try{
            Executor executor = new ThreadPoolExecutor(2, 2, 20, TimeUnit.SECONDS, new ArrayBlockingQueue<>(4));
            while(true) {
                Socket connection = server.accept();
                executor.execute(() -> {
                    try {
                        server.handle(connection);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });
            }
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}