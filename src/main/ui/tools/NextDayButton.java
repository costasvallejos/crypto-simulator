package ui.tools;

import javax.swing.*;

import ui.Setup;
import ui.MainMenuPanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;

public class NextDayButton implements ActionListener {
    
    private Setup setup;

    private static JButton next;
 
    public NextDayButton(Setup setup, MainMenuPanel mainMenuPanel) {
        next = new JButton("next");
        next.addActionListener(this);
        mainMenuPanel.add(next);
        this.setup = setup;
    }
 
    public void actionPerformed(ActionEvent e) {
        setup.handleNextDay();
        System.out.println("next day clicked");
    }
}
