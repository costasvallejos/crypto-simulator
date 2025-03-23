package ui;

import ui.Setup;
import ui.tools.NextDayButton;
import ui.tools.ReloadButton;
import ui.tools.SaveButton;
 
import javax.swing.*;
import java.awt.*;

import java.awt.event.ActionListener;

public class MainMenuPanel extends JPanel {
    
    private Setup setup;
    
    private CryptoMarketSimulator cms;
    private static NextDayButton next;
    private static SaveButton save;
    private static ReloadButton reload;

    public static final int MAIN_MENU_WIDTH = 1000;
    public static final int MAIN_MENU_HEIGHT = 100;

    public MainMenuPanel(Setup setup) {
        next = new NextDayButton(setup, this);
        save = new SaveButton(setup, this);
        reload = new ReloadButton(setup, this);
        setBorder(BorderFactory.createLineBorder(Color.black));
        setPreferredSize(new Dimension(MAIN_MENU_WIDTH, MAIN_MENU_HEIGHT));
        this.setup = setup;
    }
}
