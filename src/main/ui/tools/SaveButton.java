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

public class SaveButton implements ActionListener {
    private Setup setup;
    private static JButton save;

    public SaveButton(Setup setup, MainMenuPanel mp) {
        save = new JButton("save");
        save.addActionListener(this);
        mp.add(save);
        this.setup = setup;
    }

    public void actionPerformed(ActionEvent e) {
        setup.handleSave();
        System.out.println("saved status");
    }
}

