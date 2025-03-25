package ui;

import ui.Setup;
import javax.swing.*;
import java.awt.*;

public class CryptoMarketSimulator extends JFrame {
    public static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    public static final int WIDTH = 1200;
    public static final int HEIGHT = 800;
    private UserAccountPanel userAccountPanel;
    private CryptosPanel cryptosPanel;
    private Setup setup;
    private MainMenuPanel mainMenuPanel;

    @SuppressWarnings("methodlength")
    public CryptoMarketSimulator() {
        super("Crypto Market Simulator");
        setup = new Setup();
        userAccountPanel = new UserAccountPanel(setup, setup.getUserAccount());
        cryptosPanel = new CryptosPanel(setup, setup.getCryptos(), this);
        mainMenuPanel = new MainMenuPanel(setup);
        setup.setCryptosPanel(cryptosPanel);
        setup.setUserAccountPanel(userAccountPanel);
        setup.setMainMenuPanel(mainMenuPanel);
        setup.setCryptoMarketSimulator(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(240, 240, 240));
        
        // Add components with padding
        JPanel mainContent = new JPanel(new BorderLayout(10, 10));
        mainContent.setBackground(new Color(240, 240, 240));
        mainContent.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        mainContent.add(cryptosPanel, BorderLayout.CENTER);
        mainContent.add(userAccountPanel, BorderLayout.EAST);
        mainContent.add(mainMenuPanel, BorderLayout.SOUTH);
        
        add(mainContent);

        setLocationRelativeTo(null);
        setSize(WIDTH, HEIGHT);
        setMinimumSize(new Dimension(1000, 600));
        setResizable(true);

        setVisible(true);
    }

    public void showError(String s) {
        JOptionPane.showMessageDialog(this, s, "Error", JOptionPane.ERROR_MESSAGE);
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
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> new CryptoMarketSimulator());
    }
}
