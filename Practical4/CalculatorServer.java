
// PL-04 Calculator Server: receives "num1 op num2" over a socket and returns the result
import java.io.*;
import java.net.*;

public class CalculatorServer {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(5002);
        System.out.println("Calculator server listening on port 5002");
        while (true) {
            Socket client = server.accept();
            new Thread(() -> handle(client)).start();      // one thread per client
        }
    }

    static void handle(Socket client) {
        System.out.println("Client connected: " + client.getRemoteSocketAddress());
        try (client;
             BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
             PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
            String expr;
            while ((expr = in.readLine()) != null) {
                String result = calculate(expr);
                System.out.println(expr + " = " + result);
                out.println(result);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Client disconnected");
    }

    static String calculate(String expr) {
        String[] p = expr.trim().split("\\s+");
        if (p.length != 3) return "Error: use format  num1 op num2";
        try {
            double a = Double.parseDouble(p[0]), b = Double.parseDouble(p[2]);
            return switch (p[1]) {
                case "+" -> String.valueOf(a + b);
                case "-" -> String.valueOf(a - b);
                case "*" -> String.valueOf(a * b);
                case "/" -> b == 0 ? "Error: division by zero" : String.valueOf(a / b);
                default -> "Error: unknown operator " + p[1];
            };
        } catch (NumberFormatException e) {
            return "Error: invalid number";
        }
    }
}
