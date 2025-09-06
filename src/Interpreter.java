public class Interpreter {

    public Interpreter() {
    }

    public String interpret(String[] message,DataStore dataStore) {
        String response;
        if(message[0].equalsIgnoreCase("ping")) response = "pong";
        else if(message[0].equalsIgnoreCase("echo")) response =  message[1];
        else if(message[0].equalsIgnoreCase("quit")) response = message[0];
        else if(message[0].equalsIgnoreCase("set")) {
            boolean flag = dataStore.set(message[1], message[2]);
            response = flag ? "Ok" : "Error";
        }
        else if(message[0].equalsIgnoreCase("get")) {
            response = dataStore.get(message[1]);
        }
        else if(message[0].equalsIgnoreCase("delete")) {
            boolean flag = dataStore.delete(message[1]);
            response = flag ? "Ok" : "Key not Found";
        }
        else response = "Invalid Input";
        return "+" + response + "\r\n";
    }

}
