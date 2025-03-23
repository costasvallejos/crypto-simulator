package ui;

import ui.Setup;
import javax.swing.*;
import java.awt.*;

public class CryptoMarketSimulator extends JFrame {
    public static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    public static final int WIDTH = (int) SCREEN_SIZE.getWidth();
    public static final int HEIGHT = (int) SCREEN_SIZE.getHeight();
    private UserAccountPanel userAccountPanel;
    private CryptosPanel cryptosPanel;
    private Setup setup;
    private MainMenuPanel mainMenuPanel;

    public CryptoMarketSimulator() {
        super("crypto market simulator");
        setup = new Setup();
        userAccountPanel = new UserAccountPanel(setup);
        cryptosPanel = new CryptosPanel(setup, setup.getCryptos());
        mainMenuPanel = new MainMenuPanel(setup);

        add(cryptosPanel);
        add(userAccountPanel, BorderLayout.EAST);
        add(mainMenuPanel, BorderLayout.SOUTH);

        setSize(WIDTH, HEIGHT);

        setVisible(true);
    }

    public static void main(String[] args) {
        new CryptoMarketSimulator();
    }
}
