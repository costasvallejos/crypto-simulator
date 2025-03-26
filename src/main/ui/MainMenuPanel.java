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
    public static final int MAIN_MENU_HEIGHT = 80;

    public MainMenuPanel(Setup setup) {
        setLayout(new GridLayout(1, 3, 10, 0));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setBackground(new Color(220, 220, 220));
        next = new NextDayButton(setup, this);
        save = new SaveButton(setup, this);
        reload = new ReloadButton(setup, this);
        styleButton(next.getButton(), "Next Day", new Color(100, 100, 100));
        styleButton(save.getButton(), "Save", new Color(120, 120, 120));
        styleButton(reload.getButton(), "Reload", new Color(140, 140, 140));
        
        // Add buttons to panel
        add(next.getButton());
        add(save.getButton());
        add(reload.getButton());
        setPreferredSize(new Dimension(MAIN_MENU_WIDTH, MAIN_MENU_HEIGHT));
        this.setup = setup;
    }

    private void styleButton(JButton button, String text, Color color) {
        button.setText(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Add hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.brighter());
            }
            
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });
    }
}
