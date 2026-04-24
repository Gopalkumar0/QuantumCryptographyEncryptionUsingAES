import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.util.Base64;

public class Step3_Encrypt {

    public static void main(String[] args) throws Exception {

        String message = "Hello Sir";

        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(128);
        SecretKey key = keyGen.generateKey();

        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, key);

        byte[] encrypted = cipher.doFinal(message.getBytes());
        String enc = Base64.getEncoder().encodeToString(encrypted);

        System.out.println("Step 3: Encrypted Message:");
        System.out.println(enc);
    }
}