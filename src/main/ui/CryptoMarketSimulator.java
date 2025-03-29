package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import model.EventLog;

// The main application window that initializes and manages all UI components of the
// cryptocurrency market simulator.
public class CryptoMarketSimulator extends JFrame {
    public static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    public static final int WIDTH = 1200;
    public static final int HEIGHT = 800;
    private UserAccountPanel userAccountPanel;
    private CryptosPanel cryptosPanel;
    private Setup setup;
    private MainMenuPanel mainMenuPanel;

    // EFFECTS: Creates a new CryptoMarketSimulator window with all necessary components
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


        // Add window listener to print event log when closing
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                EventLog el = EventLog.getInstance();
                for (model.Event next : el) {
                    System.out.println(next.toString());
                }
            }
        });

        setVisible(true);
    }

     // MODIFIES: this
    // EFFECTS: Displays an error message dialog with the given message
    public void showError(String s) {
        JOptionPane.showMessageDialog(this, s, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // EFFECTS: Returns the user account panel
    public UserAccountPanel getUserAccountPanel() {
        return userAccountPanel;
    }

    // EFFECTS: Returns the cryptos panel
    public CryptosPanel getCryptosPanel() {
        return cryptosPanel;
    }

    // EFFECTS: Returns the main menu panel
    public MainMenuPanel getMainMenuPanel() {
        return mainMenuPanel;
    }

    // EFFECTS: Returns the setup object
    public Setup getSetup() {
        return setup;
    }

    // EFFECTS: Initializes and runs the application
    public static void main(String[] args) {
        new CryptoMarketSimulator();
    }
}
