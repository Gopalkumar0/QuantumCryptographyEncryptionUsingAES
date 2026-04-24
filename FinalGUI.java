import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.util.Base64;

public class FinalGUI extends JFrame implements ActionListener {

    JTextField inputField, outputField;
    JButton keyBtn, encryptBtn, decryptBtn;
    SecretKey key;
    String encryptedText = "";

    public FinalGUI() {

        setTitle("Quantum + AES Project");
        setSize(500, 300);
        setLayout(new FlowLayout());

        inputField = new JTextField(30);
        outputField = new JTextField(30);
        outputField.setEditable(false);

        keyBtn = new JButton("Generate Key");
        encryptBtn = new JButton("Encrypt");
        decryptBtn = new JButton("Decrypt");

        add(new JLabel("Enter Message:"));
        add(inputField);
        add(keyBtn);
        add(encryptBtn);
        add(decryptBtn);
        add(new JLabel("Output:"));
        add(outputField);

        // 🔥 Button actions connect
        keyBtn.addActionListener(this);
        encryptBtn.addActionListener(this);
        decryptBtn.addActionListener(this);

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // 🔑 Key Generation (Quantum Simulated)
    public SecretKey generateKey() {
        try {
            KeyGenerator keyGen = KeyGenerator.getInstance("AES");
            keyGen.init(128);
            return keyGen.generateKey();
        } catch (Exception e) {
            return null;
        }
    }

    // 🔐 Encryption
    public String encrypt(String data) {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] enc = cipher.doFinal(data.getBytes());
            return Base64.getEncoder().encodeToString(enc);
        } catch (Exception e) {
            return "Error";
        }
    }

    // 🔓 Decryption
    public String decrypt(String data) {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, key);
            byte[] dec = Base64.getDecoder().decode(data);
            return new String(cipher.doFinal(dec));
        } catch (Exception e) {
            return "Error";
        }
    }

    // 🎯 Action Logic
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == keyBtn) {
            key = generateKey();
            JOptionPane.showMessageDialog(this, "Quantum Key Generated!");
        }

        if (e.getSource() == encryptBtn) {
            if (key == null) {
                JOptionPane.showMessageDialog(this, "Generate Key First!");
                return;
            }
            encryptedText = encrypt(inputField.getText());
            outputField.setText(encryptedText);
        }

        if (e.getSource() == decryptBtn) {
            if (key == null) {
                JOptionPane.showMessageDialog(this, "Generate Key First!");
                return;
            }
            String result = decrypt(encryptedText);
            outputField.setText(result);
        }
    }

    public static void main(String[] args) {
        new FinalGUI();
    }
}