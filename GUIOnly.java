import javax.swing.*;
import java.awt.*;

public class GUIOnly {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Quantum + AES Project");
        frame.setSize(500, 300);
        frame.setLayout(new FlowLayout());

        JLabel title = new JLabel("Quantum + AES Encryption");
        JTextField inputField = new JTextField(30);
        JTextField outputField = new JTextField(30);
        outputField.setEditable(false);

        JButton keyBtn = new JButton("Generate Key");
        JButton encryptBtn = new JButton("Encrypt");
        JButton decryptBtn = new JButton("Decrypt");

        frame.add(title);
        frame.add(new JLabel("Enter Message:"));
        frame.add(inputField);
        frame.add(keyBtn);
        frame.add(encryptBtn);
        frame.add(decryptBtn);
        frame.add(new JLabel("Output:"));
        frame.add(outputField);

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}