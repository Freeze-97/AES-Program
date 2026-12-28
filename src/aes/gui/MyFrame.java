package aes.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 * Frame object using AES algorithm to
 * encrypt and decrypt text via a GUI
 */

public class MyFrame extends JFrame implements ActionListener{
	private static final long serialVersionUID = 1L;
	private AesAlgorithm aes;
	private JTextArea inputArea;
	private JTextArea outputArea;
	private JButton encryptButton;
	private JButton decryptButton;
	private boolean canDecrypt = false; // So user cannot decrypt plaintext

	MyFrame() {
		// Create aes object with 256-bit key
		try {
			aes = new AesAlgorithm(256);
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		}
		
		this.setTitle("AES Implementation");
		this.setSize(700, 400); // x and y dimension
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Exit completely when pressing close button
		
		// Main panel to be divided into left and right side
		JPanel mainPanel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Padding
		
		// Input section
		JPanel inputPanel = new JPanel(new BorderLayout(5,5));
		
		JLabel inputText = new JLabel();
		inputText.setText("Enter text");
		inputText.setHorizontalAlignment(JLabel.CENTER);
		
		inputArea = new JTextArea(7, 20); // Text box for user to input
		inputArea.setMargin(new Insets(10, 10, 10, 10));
		inputArea.setLineWrap(true);
		
		JScrollPane inputScroll = new JScrollPane(inputArea);
		
		encryptButton = new JButton("Encrypt");
		encryptButton.addActionListener(this);
		
		JPanel inputButtonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		inputButtonPanel.add(encryptButton);
		
		inputPanel.add(inputText, BorderLayout.NORTH);
		inputPanel.add(inputScroll, BorderLayout.CENTER);
		inputPanel.add(inputButtonPanel, BorderLayout.SOUTH);
		
		// Output of encryption section
		JPanel outputPanel = new JPanel(new BorderLayout(5,5));
		
		JLabel outputText = new JLabel();
		outputText.setText("Encrypted/Decrypted text");
		outputText.setHorizontalAlignment(JLabel.CENTER);
		
		outputArea = new JTextArea(7, 20);
		outputArea.setMargin(new Insets(10, 10, 10, 10));
		outputArea.setEditable(false); // So user can't edit the textarea to the right
		outputArea.setLineWrap(true);
		
		JScrollPane outputScroll = new JScrollPane(outputArea);
		
		decryptButton = new JButton("Decrypt");
		decryptButton.addActionListener(this);
		
		JPanel outputButtonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		outputButtonPanel.add(decryptButton);
		
		outputPanel.add(outputText, BorderLayout.NORTH);
		outputPanel.add(outputScroll, BorderLayout.CENTER);
		outputPanel.add(outputButtonPanel, BorderLayout.SOUTH);
		
		// Add both panels to the mainpanel
        // GridBagConstraints settings for centering
        gbc.gridx = 0; // First column
        gbc.gridy = 0; // First row
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(inputPanel, gbc);
        
        // Right panel
        gbc.gridx = 1; // Second column
        mainPanel.add(outputPanel, gbc);

        // Add to main frame
        this.add(mainPanel, BorderLayout.CENTER);
        this.setLocationRelativeTo(null); // Center on screen
        this.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == encryptButton) {
			String plainText = inputArea.getText();
			try {
				String encryptedText = aes.encrypt(plainText);
				outputArea.setText(encryptedText);
			} catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException | IllegalBlockSizeException
					| BadPaddingException e1) {
				e1.printStackTrace();
			}
			canDecrypt = true;
		}
		
		if(e.getSource() == decryptButton && canDecrypt) { // Only if text is encrypted
			String cipherText = outputArea.getText();
			try {
				String decryptedText = aes.decrypt(cipherText);
				outputArea.setText(decryptedText);
			} catch (InvalidKeyException | IllegalBlockSizeException | BadPaddingException | NoSuchAlgorithmException
					| NoSuchPaddingException e1) {
				e1.printStackTrace();
			}
			canDecrypt = false;
		}
	}
}
