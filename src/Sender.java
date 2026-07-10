import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Sender {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 11000;

        try (Socket socket = new Socket(host, port);
             PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             Scanner consoleInput = new Scanner(System.in)) {

            System.out.println("[Sender] Verbunden mit Empfänger!");
            System.out.println("--- Chat gestartet (Schreibe 'bye' zum Beenden) ---");

            while (true) {
                // 1. Nachricht in die Konsole eintippen
                System.out.print("Deine Nachricht: ");
                String myMessage = consoleInput.nextLine();

                // Nachricht an den Empfänger senden
                output.println(myMessage);

                if (myMessage.equalsIgnoreCase("bye")) {
                    System.out.println("[Sender] Chat beendet.");
                    break;
                }

                // 2. Auf die Antwort des Empfängers warten
                String responseFromReceiver = input.readLine();
                if (responseFromReceiver == "bye"|| responseFromReceiver.equalsIgnoreCase("bye")) {
                    System.out.println("[Sender] Der Empfänger hat den Chat verlassen.");
                    break;
                }

                System.out.println("Empfänger: " + responseFromReceiver);
            }

        } catch (IOException e) {
            System.out.println("[Sender] Fehler: " + e.getMessage());
        }
    }
}