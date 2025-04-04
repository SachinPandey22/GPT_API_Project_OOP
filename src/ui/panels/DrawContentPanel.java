package ui.panels;

import java.awt.*;
import javax.swing.*;
import listeners.SendDrawRequestButtonListener;

public class DrawContentPanel extends AbstractContentPanel {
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

        // Create a send-draw listener
        SendDrawRequestButtonListener listener = new SendDrawRequestButtonListener(
                modelField, promptField, userField, responseArea, apiKey);

        addButton("Send Draw Request", listener, gbc, row++);
        addLabelAndTextComponent("Image URL Response:", responseArea, gbc, row++);
    }
}
