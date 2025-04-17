package ui.tabs;

import java.awt.*;
import javax.swing.*;
import listeners.SendDrawRequestButtonListener;
import ui.panels.DrawContentPanel;
import ui.panels.ImagePanel;

public class DrawTab extends AbstractCreateTab {
    private final JTextField modelField;
    private final JTextField promptField;
    private final JTextField userField;
    private final JTextArea responseArea;
    private final String apiKey;

    public DrawTab(JTextField modelField, JTextField promptField, JTextField userField,
            JTextArea responseArea, String apiKey) {
        this.modelField = modelField;
        this.promptField = promptField;
        this.userField = userField;
        this.responseArea = responseArea;
        this.apiKey = apiKey;
    }

    @Override
    public JPanel createTab() {
        JPanel drawPanel = new JPanel(new BorderLayout());

        // Step 1: Image panel at the top
        ImagePanel imagePanel = new ImagePanel();
        imagePanel.setPreferredSize(new Dimension(400, 380));
        imagePanel.setImageFromUrl(getClass().getClassLoader().getResource("resources/MyOwnImage.png").toString());

        drawPanel.add(imagePanel, BorderLayout.NORTH);

        // Step 2: Draw content panel
        DrawContentPanel drawContentPanel = new DrawContentPanel(
                modelField, promptField, userField, responseArea, apiKey);

        // Step 3: Listener for button, pass imagePanel
        SendDrawRequestButtonListener listener = new SendDrawRequestButtonListener(
                modelField, promptField, userField, responseArea, apiKey, imagePanel);

        drawContentPanel.getSendButton().addActionListener(listener);

        // Step 4: Add content panel to main panel
        drawPanel.add(drawContentPanel, BorderLayout.CENTER);

        return drawPanel;
    }
}
