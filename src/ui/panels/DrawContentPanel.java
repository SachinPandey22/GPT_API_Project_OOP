package ui.panels;

import java.awt.*;
import javax.swing.*;

public class DrawContentPanel extends AbstractContentPanel {
    private JButton sendButton;

    public DrawContentPanel(
            JTextField modelField,
            JTextField promptField,
            JTextField userField,
            JTextArea responseArea,
            String apiKey) {

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Add padding around components
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        addLabelAndTextComponent("Model (dall-e-2 or dall-e-3):", modelField, gbc, row++);
        addLabelAndTextComponent("Prompt:", promptField, gbc, row++);
        addLabelAndTextComponent("User (NetID):", userField, gbc, row++);

        sendButton = new JButton("Send Draw Request");
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        add(sendButton, gbc);
        row++;

        addLabelAndTextComponent("Image URL Response:", responseArea, gbc, row++);
    }

    // Expose the button to DrawTab.java
    public JButton getSendButton() {
        return sendButton;
    }
}
