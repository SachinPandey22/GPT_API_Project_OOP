package ui.panels;

import java.awt.*;
import javax.swing.*;

public class DrawContentPanel extends AbstractContentPanel {
    private JTextField promptField;
    private JTextField modelField;
    private JButton sendButton;
    private JLabel imageLabel;

    public DrawContentPanel() {
        setLayout(new BorderLayout());

        // Top panel for input
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(3, 2, 10, 10));

        inputPanel.add(new JLabel("Prompt:"));
        promptField = new JTextField();
        inputPanel.add(promptField);

        inputPanel.add(new JLabel("Model (dall-e-2 or dall-e-3):"));
        modelField = new JTextField();
        inputPanel.add(modelField);

        sendButton = new JButton("Generate Image");
        inputPanel.add(sendButton);

        add(inputPanel, BorderLayout.NORTH);

        // Image display
        imageLabel = new JLabel("Image will appear here", SwingConstants.CENTER);
        add(imageLabel, BorderLayout.CENTER);
    }

    // Getters
    public String getPrompt() {
        return promptField.getText();
    }

    public String getModel() {
        return modelField.getText();
    }

    public JButton getSendButton() {
        return sendButton;
    }

    public void setImage(String imageUrl) {
        try {
            ImageIcon imageIcon = new ImageIcon(new java.net.URL(imageUrl));
            imageLabel.setIcon(imageIcon);
            imageLabel.setText(""); // Remove placeholder text
        } catch (Exception e) {
            imageLabel.setText("Failed to load image.");
            e.printStackTrace();
        }
    }
}
//first test