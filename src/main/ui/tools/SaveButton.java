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

// A button that saves the current state of the simulation. 
public class SaveButton implements ActionListener {
    private Setup setup;
    private static JButton save;

    // EFFECTS: Creates a new SaveButton with the given setup
    public SaveButton(Setup setup, MainMenuPanel mp) {
        save = new JButton("Save");
        save.addActionListener(this);
        this.setup = setup;
    }

    // MODIFIES: setup
    // EFFECTS: Handles the save button click by persisting the current state
    public void actionPerformed(ActionEvent e) {
        setup.handleSave();
        System.out.println("save");
    }

    // EFFECTS: Returns the save button component
    public JButton getButton() {
        return save;
    }
}

