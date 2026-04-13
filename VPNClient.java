import java.io.*;
import java.net.*;

public class VPNClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);

            BufferedWriter out = new BufferedWriter(
                new OutputStreamWriter(socket.getOutputStream())
            );

            String message = "Hello through VPN!";
            String encryptedMsg = AESUtil.encrypt(message);

            System.out.println("Original Message: " + message);
            System.out.println("Encrypted Message: " + encryptedMsg);

            out.write(encryptedMsg);
            out.newLine();
            out.flush();

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}