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

public class ReloadButton implements ActionListener {
    private Setup setup;
    private static JButton reload;

    public ReloadButton(Setup setup, MainMenuPanel mp) {
        reload = new JButton("Reload");
        reload.addActionListener(this);
        this.setup = setup;
    }

    public void actionPerformed(ActionEvent e) {
        setup.handleReload();
        System.out.println("reload");
    }

    public JButton getButton() {
        return reload;
    }
}
