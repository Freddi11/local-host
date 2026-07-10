import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Empfaenger {
    public static void main(String[] args) {
        int port = 11000;

        System.out.println("[Empfänger] Warte auf Verbindung...");

        try (ServerSocket serverSocket = new ServerSocket(port);
             Socket socket = serverSocket.accept();
             BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
             Scanner consoleInput = new Scanner(System.in)) {

            String message = input.readLine();
            System.out.println("[Empfänger] Sender ist im Chat!");
            System.out.println("--- Chat gestartet (Schreibe 'bye' zum Beenden) ---");

            // Die Schleife läuft, solange Nachrichten empfangen werden
            while (message  != null) {
                System.out.println("Sender: " +message) ;

                if (message.equalsIgnoreCase("bye")) {
                    System.out.println("[Empfänger] Der Sender hat den Chat verlassen.");
                    break;
                }

                // Jetzt bist du dran: Text in die Konsole eintippen
                System.out.print("Deine Antwort: ");
                String myResponse = consoleInput.nextLine();

                // Nachricht senden
                output.println(myResponse);

                if (myResponse.equalsIgnoreCase("bye")) {
                    System.out.println("[Empfänger] Chat beendet.");
                    break;
                }
                message = input.readLine();
            }

        } catch (IOException e) {
            System.out.println("[Empfänger] Fehler: " + e.getMessage());
        }
    }
}
