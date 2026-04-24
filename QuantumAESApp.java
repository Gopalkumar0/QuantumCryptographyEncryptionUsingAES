import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.nio.file.*;

public class QuantumAESApp extends JFrame {

    private JTextField fileField, keyField;
    private File selectedFile;

    public QuantumAESApp() {
        setTitle("Quantum AES Encryption");
        setSize(500, 250);
        setLayout(new FlowLayout());

        JButton selectBtn = new JButton("Select File");
        JButton keyBtn = new JButton("Generate Key");
        JButton encBtn = new JButton("Encrypt");
        JButton decBtn = new JButton("Decrypt");

        fileField = new JTextField(30);
        keyField = new JTextField(30);

        add(selectBtn);
        add(fileField);
        add(keyBtn);
        add(keyField);
        add(encBtn);
        add(decBtn);

        // Select file
        selectBtn.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = fc.getSelectedFile();
                fileField.setText(selectedFile.getAbsolutePath());
            }
        });

        // Generate Key
        keyBtn.addActionListener(e -> {
            String key = QuantumKeyGenerator.generateKey(16);
            keyField.setText(key);
        });

        // Encrypt
        encBtn.addActionListener(e -> {
            try {
                byte[] data = Files.readAllBytes(selectedFile.toPath());
                byte[] enc = AESUtil.encrypt(data, keyField.getText());
                Files.write(Paths.get(selectedFile.getAbsolutePath() + ".enc"), enc);
                JOptionPane.showMessageDialog(this, "Encrypted!");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // Decrypt
        decBtn.addActionListener(e -> {
            try {
                byte[] data = Files.readAllBytes(selectedFile.toPath());
                byte[] dec = AESUtil.decrypt(data, keyField.getText());
                Files.write(Paths.get(selectedFile.getAbsolutePath() + ".dec"), dec);
                JOptionPane.showMessageDialog(this, "Decrypted!");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new QuantumAESApp();
    }
}