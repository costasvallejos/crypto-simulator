package ui;

import javax.swing.*;

import ui.Setup;

import java.awt.*;

public class UserAccountPanel extends JPanel {

    private static JLabel profileLabel;
    private Setup setup;
    public static final int USER_ACCOUNT_WIDTH = (int) (CryptoMarketSimulator.WIDTH * 0.4);
    public static final int USER_ACCOUNT_HEIGHT = (int) (CryptoMarketSimulator.HEIGHT * 0.8);

    public UserAccountPanel(Setup setup) {
        setBorder(BorderFactory.createLineBorder(Color.black));
        profileLabel = new JLabel("user account");
        add(profileLabel);
        setPreferredSize(new Dimension(USER_ACCOUNT_WIDTH, USER_ACCOUNT_HEIGHT));
        this.setup = setup;
    }
    
}
