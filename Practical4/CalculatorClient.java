
// PL-04 Calculator Client: sends expressions like "10 + 5", type 'exit' to quit
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class CalculatorClient {
    public static void main(String[] args) throws IOException {
        try (Socket socket = new Socket("localhost", 5002);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner sc = new Scanner(System.in)) {
            System.out.println("Connected to calculator server");
            while (true) {
                System.out.print("Enter expression (e.g. 10 + 5) or exit: ");
                String expr = sc.nextLine();
                if (expr.equals("exit")) break;
                out.println(expr);
                System.out.println("Result: " + in.readLine());
            }
        }
    }
}
