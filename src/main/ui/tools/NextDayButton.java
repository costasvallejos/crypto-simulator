package ui.tools;

import model.Crypto;
import ui.Setup;
import ui.MainMenuPanel;
import ui.CryptoPanel;
import ui.CryptosPanel;
import javax.swing.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;

public class NextDayButton implements ActionListener {
    
    private Setup setup;

    private static JButton next;
 
    public NextDayButton(Setup setup, MainMenuPanel mp) {
        next = new JButton("Next Day");
        next.addActionListener(this);
        this.setup = setup;
    }
 
    public void actionPerformed(ActionEvent e) {
        setup.handleNextDay();
        System.out.println("next day");
    }

    public JButton getButton() {
        return next;
    }
    
}
