package ui;

import javax.swing.*;

import ui.Setup;
import model.UserAccount;

import java.awt.*;
import java.math.BigDecimal;

public class UserAccountPanel extends JPanel {

    private JLabel userAccountLabel;
    private JLabel netWorth;
    private JLabel profit;
    private JLabel funds;
    private Setup setup;
    public static final int USER_ACCOUNT_WIDTH = 400;
    public static final int USER_ACCOUNT_HEIGHT = 700;

    public UserAccountPanel(Setup setup, UserAccount u) {
        setBorder(BorderFactory.createLineBorder(Color.black));
        userAccountLabel = new JLabel("user account");
        netWorth = new JLabel();
        setNetWorthLabel(Double.toString(u.getTotalAccountValue()));
        profit = new JLabel();
        setProfitLabel(Double.toString(u.getTotalGrowthInDollars()));
        funds = new JLabel();
        setFundsLabel(Double.toString(u.getBalance()));
        add(userAccountLabel);
        add(netWorth);
        add(profit);
        add(funds);
        setPreferredSize(new Dimension(USER_ACCOUNT_WIDTH, USER_ACCOUNT_HEIGHT));
        this.setup = setup;
    }

    public void setNetWorthLabel(String netWorth) {
        this.netWorth.setText(netWorth);
    }

    public void setProfitLabel(String profit) {
        this.netWorth.setText(profit);
    }
 
    public void setFundsLabel(String funds) {
        this.netWorth.setText(funds);
    }
}
