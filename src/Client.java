import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Client {
    public static void main(String args[]) throws IOException {
        Socket connection;
        int port = 1545;
        String ip = "127.0.0.1";
        OutputStream outputStream;
        InputStream inputStream;
        Scanner scanner = new Scanner(System.in);
        connection = new Socket(ip, port);
        outputStream = connection.getOutputStream();
        inputStream = connection.getInputStream();
        BufferedReader bufferedInputStream = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        try {
            while(true) {
                System.out.println("Waiting for input.....");
                String input = scanner.nextLine();
                input = input.replace("\\r", "\r").replace("\\n", "\n");
                outputStream.write((input).getBytes(StandardCharsets.UTF_8));
                outputStream.flush();
                String recievedMessage = bufferedInputStream.readLine();
                System.out.println("Received Message: "+ recievedMessage);;
            }
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
