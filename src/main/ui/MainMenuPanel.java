package ui;

import ui.Setup;
 
import javax.swing.*;
import java.awt.*;

public class MainMenuPanel extends JPanel {
    
    private Setup setup;
    public static final int MENU_WIDTH = (int) (CryptoMarketSimulator.WIDTH);
    public static final int MENU_HEIGHT = (int) (CryptoMarketSimulator.HEIGHT * 0.2);

    public MainMenuPanel(Setup setup) {
        setBorder(BorderFactory.createLineBorder(Color.black));
        setPreferredSize(new Dimension(MENU_WIDTH, MENU_HEIGHT));
        this.setup = setup;
    }
}
