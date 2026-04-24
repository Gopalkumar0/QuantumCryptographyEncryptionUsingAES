import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.crypto.*;
import java.util.Base64;

public class FinalProject extends JFrame implements ActionListener {

    JTextField input, output;
    JButton keyBtn, encBtn, decBtn;
    SecretKey key;
    String encryptedText = "";

    public FinalProject() {

        setTitle("Quantum + AES Project");
        setSize(500, 300);
        setLayout(new FlowLayout());

        input = new JTextField(30);
        output = new JTextField(30);
        output.setEditable(false);

        keyBtn = new JButton("Generate Key");
        encBtn = new JButton("Encrypt");
        decBtn = new JButton("Decrypt");

        add(new JLabel("Enter Message:"));
        add(input);
        add(keyBtn);
        add(encBtn);
        add(decBtn);
        add(new JLabel("Output:"));
        add(output);

        keyBtn.addActionListener(this);
        encBtn.addActionListener(this);
        decBtn.addActionListener(this);

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public SecretKey generateKey() throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(128);
        return keyGen.generateKey();
    }

    public String encrypt(String data) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        return Base64.getEncoder().encodeToString(cipher.doFinal(data.getBytes()));
    }

    public String decrypt(String data) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, key);
        return new String(cipher.doFinal(Base64.getDecoder().decode(data)));
    }

    public void actionPerformed(ActionEvent e) {

        try {
            if (e.getSource() == keyBtn) {
                key = generateKey();
                JOptionPane.showMessageDialog(this, "Key Generated!");
            }

            if (e.getSource() == encBtn) {
                encryptedText = encrypt(input.getText());
                output.setText(encryptedText);
            }

            if (e.getSource() == decBtn) {
                String result = decrypt(encryptedText);
                output.setText(result);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new FinalProject();
    }
}