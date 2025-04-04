package ui.tabs;

import ui.panels.DrawContentPanel;

public class DrawTabComponents {
    private final DrawContentPanel drawContentPanel;

    public DrawTabComponents() {
        drawContentPanel = new DrawContentPanel();
    }

    public DrawContentPanel getDrawContentPanel() {
        return drawContentPanel;
    }
}
