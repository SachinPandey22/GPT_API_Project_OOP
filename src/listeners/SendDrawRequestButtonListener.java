package listeners;

import apiOperations.DrawCompletions;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class SendDrawRequestButtonListener implements ActionListener {
    private ui.panels.ImagePanel imagePanel;

    private JTextField modelField, promptField, userField;
    private JTextArea responseArea;
    private String apiKey;

public SendDrawRequestButtonListener(JTextField modelField, JTextField promptField,
    JTextField userField, JTextArea responseArea, String apiKey, ui.panels.ImagePanel imagePanel) {
    this.modelField = modelField;
    this.promptField = promptField;
    this.userField = userField;
    this.responseArea = responseArea;
    this.apiKey = apiKey;
    this.imagePanel = imagePanel;
}

    @Override
    public void actionPerformed(ActionEvent e) {
        String model = modelField.getText();
        String prompt = promptField.getText();
        String user = userField.getText();

        DrawCompletions drawCompletions = new DrawCompletions(apiKey, model, prompt, user);
        try {
            String responseContent = drawCompletions.execute("https://api.openai.com/v1/images/generations");
            responseArea.setText(responseContent);
            if (responseContent != null && responseContent.startsWith("http")) {
                imagePanel.setImageFromUrl(responseContent);
            }
            
        } catch (Exception ex) {
            responseArea.setText("OpenAI draw response error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
