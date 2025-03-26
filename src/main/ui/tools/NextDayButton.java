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

// A button that advances the simulation to the next day.
public class NextDayButton implements ActionListener {
    
    private Setup setup;

    private static JButton next;
 
    // EFFECTS: Creates a new NextDayButton with the given setup
    public NextDayButton(Setup setup, MainMenuPanel mp) {
        next = new JButton("Next Day");
        next.addActionListener(this);
        this.setup = setup;
    }
 
    // MODIFIES: setup
    // EFFECTS: Handles the next day button click by advancing the simulation
    public void actionPerformed(ActionEvent e) {
        setup.handleNextDay();
        System.out.println("next day");
    }

    // EFFECTS: Returns the next day button component
    public JButton getButton() {
        return next;
    }
    
}
