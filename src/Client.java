import java.io.*;
import java.net.*;
import java.security.*;
import java.security.spec.*;
import java.util.Base64;
import javax.crypto.Cipher;

public class Client {
    public static final String SERVER_HOST = "localhost";
    public static final int SERVER_PORT = 5555;

    public static void main(String[] args) {
        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader console = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.println("Server: " + in.readLine());

            String publicKeyBase64 = in.readLine();
            System.out.println("primljen javni kljuc (Base64):");
            System.out.println(publicKeyBase64);

            byte[] keyBytes = Base64.getDecoder().decode(publicKeyBase64);
            X509EncodedKeySpec keySpec = new X509EncodedKeySpec(keyBytes);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            PublicKey publicKey = keyFactory.generatePublic(keySpec);

            System.out.print("\nunesi poruku: ");
            String message = console.readLine();

            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(Cipher.ENCRYPT_MODE, publicKey);
            byte[] encryptedBytes = cipher.doFinal(message.getBytes());
            String encryptedBase64 = Base64.getEncoder().encodeToString(encryptedBytes);

            out.println(encryptedBase64);
            System.out.println("\ntekst poslat serveru");

            String serverResponse = in.readLine();
            System.out.println("Server: " + serverResponse);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
