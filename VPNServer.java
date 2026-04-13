import java.io.*;
import java.net.*;

public class VPNServer {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("VPN Server is running...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected!");

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            String encryptedMsg = in.readLine();
            System.out.println("Encrypted Received: " + encryptedMsg);

            String decryptedMsg = AESUtil.decrypt(encryptedMsg);
            System.out.println("Decrypted Message: " + decryptedMsg);

            socket.close();
            serverSocket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}