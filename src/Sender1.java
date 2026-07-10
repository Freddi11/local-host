import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Sender1 {
    public static void main() {
        String host = "localhost";
        int port = 11000;

        try (Socket socket = new Socket(host, port);
             PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             Scanner consoleInput = new Scanner(System.in)) {

            System.out.println("[Spieler1] verbunden");
            System.out.println("--- Chat gestartet (Schreibe 'bye' zum Beenden) ---");

            while (true) {
                // 1. Nachricht in die Konsole eintippen
                System.out.print("Deine Nachricht: ");
                String nachricht = consoleInput.nextLine();

                // Nachricht an den Empfänger senden
                output.println(nachricht);

                if (nachricht.equalsIgnoreCase("bye")) {
                    System.out.println("[Sender1] Chat beendet.");
                    break;
                }

                // 2. Auf die Antwort des Empfängers warten
                String antwort = input.readLine();
                if (antwort == "null"|| antwort.equalsIgnoreCase("bye")) {
                    System.out.println("[Sender1] Der Empfänger hat den Chat verlassen.");
                    break;
                }

                System.out.println("Empfänger: " + antwort);
            }

        } catch (IOException e) {
            System.out.println("[Sender1] Fehler: " + e.getMessage());
        }
    }
}