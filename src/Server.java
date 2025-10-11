import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Server {
    private ServerSocket socket;
    private DataStore dataStore;
    public Server(int port) throws IOException {
        socket = new ServerSocket(port);
    }

    public Socket accept() throws IOException {
        dataStore = new DataStore();
        ScheduledExecutorService sc = Executors.newScheduledThreadPool(1);
        sc.scheduleAtFixedRate(() -> {
            dataStore.deleteExpired();
        }, 0, 3, TimeUnit.MINUTES);
       return socket.accept();
    }

    public void handle(Socket connection) throws IOException {
        System.out.println("------------Server Listening-----------");
        if(connection.isConnected()) {
            System.out.println("---------Connected to Client - " + Thread.currentThread().threadId() + " ----------");
        }
        InputStream inputStream = connection.getInputStream();
        BufferedReader bufferedInputStream = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        OutputStream outputStream = connection.getOutputStream();
        Interpreter interpreter = new Interpreter();
        Parser parser = new Parser();
        while(true) {
            try {
                String[] parsedMessage = parser.parseMessage(bufferedInputStream);
                String send = interpreter.interpret(parsedMessage, dataStore);
                outputStream.write((send).getBytes(StandardCharsets.UTF_8));
                outputStream.flush();
                System.out.println("-------------Message Sent " + Thread.currentThread().threadId() + " --------------");
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
