import java.io.BufferedReader;
import java.io.IOException;

public class Parser {
    public Parser() {
    }

    public String[] parseMessage(BufferedReader message) throws IOException {
        int count = message.readLine().charAt(1) - '0';
        String[] str = new String[count];
        for(int i = 0; i < count; i++) {
            String _ = message.readLine();
            str[i] = message.readLine();
            System.out.print("Received Message: "+ str[i]);
        }
        System.out.println();
        return str;
    }
}
