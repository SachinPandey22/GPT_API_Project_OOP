package ui.panels;

import java.awt.*;
import javax.swing.*;

public class DrawContentPanel extends AbstractContentPanel {
    private JTextField promptField;
    private JTextField modelField;
    private JButton sendButton;
    private JLabel imageLabel;

    public DrawContentPanel() {
        promptField = new JTextField(20);
        modelField = new JTextField(20);
        sendButton = new JButton("Send Draw Request");
        imageLabel = new JLabel();

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));

        inputPanel.add(new JLabel("Enter prompt:"));
        inputPanel.add(promptField);

        inputPanel.add(new JLabel("Enter model (dall-e-2 or dall-e-3):"));
        inputPanel.add(modelField);

        inputPanel.add(sendButton);

        setLayout(new BorderLayout());
        add(inputPanel, BorderLayout.NORTH);
        add(imageLabel, BorderLayout.CENTER);
    }

    public JTextField getPromptField() {
        return promptField;
    }

    public JTextField getModelField() {
        return modelField;
    }

    public JButton getSendButton() {
        return sendButton;
    }

    public JLabel getImageLabel() {
        return imageLabel;
    }
}
