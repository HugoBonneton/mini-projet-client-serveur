import java.io.*;
import java.net.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Server {
    public static void main(String[] args) throws Exception {
        int port = 5000;
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Serveur en écoute sur le port " + port);

        Socket socket = serverSocket.accept();
        System.out.println("Client connecté : " + socket.getInetAddress());

        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
        );
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        String line;
        while ((line = in.readLine()) != null) {
            line = line.trim();
            String response;

            if (line.equals("PING")) {
                response = "PONG";

            } else if (line.startsWith("ECHO ")) {
                response = line.substring(5);

            } else if (line.startsWith("ADD ")) {
                String[] parts = line.split(" ");
                if (parts.length == 3) {
                    try {
                        int a = Integer.parseInt(parts[1]);
                        int b = Integer.parseInt(parts[2]);
                        response = String.valueOf(a + b);
                    } catch (NumberFormatException e) {
                        response = "ERROR format invalide";
                    }
                } else {
                    response = "ERROR format invalide";
                }

            } else if (line.equals("TIME")) {
                DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm:ss");
                response = LocalTime.now().format(fmt);

            } else if (line.equals("HELP")) {
                response = "Commandes disponibles : PING, ECHO <texte>, ADD <a> <b>, TIME, HELP, QUIT";

            } else if (line.equals("QUIT")) {
                out.println("BYE");
                System.out.println("Client déconnecté.");
                break;

            } else {
                response = "ERROR commande inconnue";
            }

            out.println(response);
        }

        socket.close();
        serverSocket.close();
        System.out.println("Serveur arrêté.");
    }
}