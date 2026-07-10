public static void main(String[] args) {
    int port = 11000;

    try (ServerSocket serverSocket = new ServerSocket(port)) {
        System.out.println("[Host] Warte auf Spieler 1 (X)...");
        // Blockiert, bis der erste Client startet:
        Socket player1 = serverSocket.accept();
        System.out.println("[Host] Spieler 1 verbunden!");

        System.out.println("[Host] Warte auf Spieler 2 (O)...");
        // Blockiert, bis der zweite Client startet:
        Socket player2 = serverSocket.accept();
        System.out.println("[Host] Spieler 2 verbunden!");

        System.out.println("[Host] Beide Spieler da! Das Spiel kann starten.");

        // Hier geht danach die Spiellogik los...

    } catch (IOException e) {
        System.out.println("Fehler beim Hosten: " + e.getMessage());
    }
}