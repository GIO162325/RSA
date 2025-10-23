import java.security.*;
import javax.crypto.Cipher;
import java.util.Base64;

public class RSA {

    public static KeyPair generateKeyPair() throws Exception {
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(2048);
        return keyGen.generateKeyPair();
    }

    public static String encrypt(String message, PublicKey publicKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] encryptedBytes = cipher.doFinal(message.getBytes());
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    public static String decrypt(String encryptedMessage, PrivateKey privateKey) throws Exception {
        byte[] bytes = Base64.getDecoder().decode(encryptedMessage);
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] decryptedBytes = cipher.doFinal(bytes);
        return new String(decryptedBytes);
    }

    public static void main(String[] args) {
        try {
            KeyPair keyPair = generateKeyPair();
            PublicKey publicKey = keyPair.getPublic();
            PrivateKey privateKey = keyPair.getPrivate();

            System.out.println("RSA kljucevi:");
            System.out.println("javni kljuc:");
            System.out.println(Base64.getEncoder().encodeToString(publicKey.getEncoded()));
            System.out.println("\nprivatni kljuc:");
            System.out.println(Base64.getEncoder().encodeToString(privateKey.getEncoded()));

            String originalMessage = "RSA test";
            System.out.println("\noriginalna poruka: " + originalMessage);

            // 3. Enkripcija javnim ključem
            String encr = encrypt(originalMessage, publicKey);
            System.out.println("\nsifrovana (Base64): " + encr);

            // 4. Dekripcija privatnim ključem
            String decr = decrypt(encr, privateKey);
            System.out.println("\ndesifrovana poruka: " + decr);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
