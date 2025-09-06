import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Server {
    private ServerSocket socket;
    private InputStream inputStream;
    private OutputStream outputStream;
    private Interpreter interpreter;
    private Parser parser;
    private DataStore dataStore;
    public Server(int port) throws IOException {
        socket = new ServerSocket(port);
        parser = new Parser();
        dataStore = new DataStore();
        ScheduledExecutorService sc = Executors.newScheduledThreadPool(1);
        sc.scheduleAtFixedRate(() -> {
            dataStore.deleteExpired();
        }, 0, 1, TimeUnit.MINUTES);
    }

    public void connect() throws IOException {
        System.out.println("------------Server Listening-----------");
        Socket connection = socket.accept();
        if(connection.isConnected()) {
            System.out.println("---------Connected to Client----------");
        }
        inputStream = connection.getInputStream();
        BufferedReader bufferedInputStream = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        outputStream = connection.getOutputStream();
        interpreter = new Interpreter();
        while(true) {
            try {
                String[] parsedMessage = parser.parseMessage(bufferedInputStream);
                String send = interpreter.interpret(parsedMessage, dataStore);
                outputStream.write((send).getBytes(StandardCharsets.UTF_8));
                outputStream.flush();
                System.out.println("-------------Message Sent--------------");
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
