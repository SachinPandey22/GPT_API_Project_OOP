package ui.tabs;

import java.awt.*;
import javax.swing.*;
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

        // Add image panel at the top
        JPanel imagePanel = new ImagePanel();
        imagePanel.setPreferredSize(new Dimension(400, 380));
        drawPanel.add(imagePanel, BorderLayout.NORTH);

        // Add main content panel
        drawPanel.add(new DrawContentPanel(modelField, promptField, userField,
                responseArea, apiKey), BorderLayout.CENTER);

        return drawPanel;
    }
}
