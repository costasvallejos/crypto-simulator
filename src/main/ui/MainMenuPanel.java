package ui;

import ui.Setup;
import ui.tools.NextDayButton;
 
import javax.swing.*;
import java.awt.*;

import java.awt.event.ActionListener;

public class MainMenuPanel extends JPanel {
    
    private Setup setup;
    
    private CryptoMarketSimulator cms;
    private static NextDayButton next;
    private static JButton save;
    private static JButton reload;

    public static final int MAIN_MENU_WIDTH = 1000;
    public static final int MAIN_MENU_HEIGHT = 100;

    public MainMenuPanel(Setup setup) {
        next = new NextDayButton(setup, this);
        save = new JButton("save");
        reload = new JButton("reload");
        add(save);
        add(reload);
        setBorder(BorderFactory.createLineBorder(Color.black));
        setPreferredSize(new Dimension(MAIN_MENU_WIDTH, MAIN_MENU_HEIGHT));
        this.setup = setup;
    }
}
