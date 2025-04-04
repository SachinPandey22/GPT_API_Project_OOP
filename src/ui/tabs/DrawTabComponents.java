package ui.tabs;

import javax.swing.*;
import utilities.TextAreaMaker;

public class DrawTabComponents {
    private JTextField modelField;
    private JTextField promptField;
    private JTextField userField;
    private JTextArea responseArea;

    public DrawTabComponents() {
        // Initialize shared components
        modelField = new JTextField("dall-e-2", 20);
        promptField = new JTextField("A sunset over San Marcos river", 30);
        userField = new JTextField("YourNetID", 20); // Replace "YourNetID" with your actual NETID

        responseArea = TextAreaMaker.createWrappedTextArea("", 8, 40);
        responseArea.setEditable(false);
    }

    public JTextField getModelField() {
        return modelField;
    }

    public JTextField getPromptField() {
        return promptField;
    }

    public JTextField getUserField() {
        return userField;
    }

    public JTextArea getResponseArea() {
        return responseArea;
    }
}
