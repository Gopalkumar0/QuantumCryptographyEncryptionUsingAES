import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class Step2_KeyGen {

    public static void main(String[] args) throws Exception {

        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(128);
        SecretKey key = keyGen.generateKey();

        System.out.println("Step 2: Quantum Key Generated!");
        System.out.println(key);
    }
}