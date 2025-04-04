package listeners;

import ui.panels.DrawContentPanel;
import apiOperations.DrawCompletions;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SendDrawRequestButtonListener implements ActionListener {
    private final DrawContentPanel drawContentPanel;

    public SendDrawRequestButtonListener(DrawContentPanel drawContentPanel) {
        this.drawContentPanel = drawContentPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String prompt = drawContentPanel.getPromptField().getText();
        String model = drawContentPanel.getModelField().getText();

        DrawCompletions drawCompletions = new DrawCompletions(prompt, model);
        String imageUrl = drawCompletions.generateImage();

        if (imageUrl != null) {
            drawContentPanel.getImageLabel().setText("");
            drawContentPanel.getImageLabel().setIcon(new javax.swing.ImageIcon(imageUrl));
        } else {
            drawContentPanel.getImageLabel().setText("Image generation failed.");
        }
    }
}
