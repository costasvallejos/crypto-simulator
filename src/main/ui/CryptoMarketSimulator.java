package ui;

import ui.Setup;
import javax.swing.*;
import java.awt.*;

public class CryptoMarketSimulator extends JFrame {
    public static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    public static final int WIDTH = 1000;
    public static final int HEIGHT = 800;
    private UserAccountPanel userAccountPanel;
    private CryptosPanel cryptosPanel;
    private Setup setup;
    private MainMenuPanel mainMenuPanel;

    public CryptoMarketSimulator() {
        super("crypto market simulator");
        setup = new Setup();
        userAccountPanel = new UserAccountPanel(setup, setup.getUserAccount());
        cryptosPanel = new CryptosPanel(setup, setup.getCryptos(), this);
        mainMenuPanel = new MainMenuPanel(setup);
        setup.setCryptosPanel(cryptosPanel);
        setup.setUserAccountPanel(userAccountPanel);
        setup.setMainMenuPanel(mainMenuPanel);
        setup.setCryptoMarketSimulator(this);

        add(cryptosPanel);
        add(userAccountPanel, BorderLayout.EAST);
        add(mainMenuPanel, BorderLayout.SOUTH);

        setSize(WIDTH, HEIGHT);

        setVisible(true);
    }

    public void showError(String s) {
        JOptionPane.showMessageDialog(this, s,"error", JOptionPane.ERROR_MESSAGE);
    }

    public UserAccountPanel getUserAccountPanel() {
        return userAccountPanel;
    }

    public CryptosPanel getCryptosPanel() {
        return cryptosPanel;
    }

    public MainMenuPanel getMainMenuPanel() {
        return mainMenuPanel;
    }

    public Setup getSetup() {
        return setup;
    }

    public static void main(String[] args) {
        new CryptoMarketSimulator();
    }
}
