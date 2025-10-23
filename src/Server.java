import java.io.*;
import java.net.*;
import java.security.*;
import java.util.Base64;
import javax.crypto.Cipher;

public class Server {
    public static final int PORT = 5555;

    public static void main(String[] args) {
        try {
            // Generisanje RSA ključeva
            KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
            keyGen.initialize(2048);
            KeyPair keyPair = keyGen.generateKeyPair();
            PrivateKey privateKey = keyPair.getPrivate();
            PublicKey publicKey = keyPair.getPublic();

            // Prikaz ključeva (Base64)
            System.out.println("javni kljuc:");
            System.out.println(Base64.getEncoder().encodeToString(publicKey.getEncoded()));
            System.out.println("privatni kljuc:");
            System.out.println(Base64.getEncoder().encodeToString(privateKey.getEncoded()));
            System.out.println("=========================");

            try (ServerSocket serverSocket = new ServerSocket(PORT)) {
                System.out.println("Server ceka klijenta...");
                try (Socket socket = serverSocket.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

                    System.out.println("Klijent povezan: " + socket.getRemoteSocketAddress());

                    out.println("Dobrodosli!");

                    String publicKeyString = Base64.getEncoder().encodeToString(publicKey.getEncoded());
                    out.println(publicKeyString);

                    String encryptedBase64 = in.readLine();
                    System.out.println("\nPrimljen sifrovani tekst (Base64):");
                    System.out.println(encryptedBase64);

                    byte[] encrBytes = Base64.getDecoder().decode(encryptedBase64);

                    Cipher cipher = Cipher.getInstance("RSA");
                    cipher.init(Cipher.DECRYPT_MODE, privateKey);
                    byte[] decrBytes = cipher.doFinal(encrBytes);

                    String decrMessage = new String(decrBytes);
                    System.out.println("\nDešifrovana poruka klijenta:");
                    System.out.println(decrMessage);

                    out.println("Server je uspešno dešifrovao tvoju poruku!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
