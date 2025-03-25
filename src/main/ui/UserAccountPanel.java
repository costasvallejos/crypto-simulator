package ui;

import javax.swing.*;

import model.UserAccount;
import model.TransactionHistory;

import java.awt.*;

public class UserAccountPanel extends JPanel {

    private JLabel userAccountLabel;
    private JLabel netWorth;
    private JLabel profit;
    private JLabel funds;
    private Setup setup;
    public static final int USER_ACCOUNT_WIDTH = 300;
    public static final int USER_ACCOUNT_HEIGHT = 700;
    private TransactionsPanel transactionsPanel;
    private JButton addFundsButton;
    private UserAccount userAccount;
    private JButton withdrawFundsButton;

    @SuppressWarnings("methodlength")
    public UserAccountPanel(Setup setup, UserAccount u) {
        
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        setBackground(Color.WHITE);
        
        this.userAccount = u;
        this.setup = setup;
        
        // Title
        userAccountLabel = new JLabel("Account Overview");
        userAccountLabel.setFont(new Font("Arial", Font.BOLD, 20));
        userAccountLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Account Info Panel
        JPanel accountInfoPanel = new JPanel();
        accountInfoPanel.setLayout(new BoxLayout(accountInfoPanel, BoxLayout.Y_AXIS));
        accountInfoPanel.setBackground(Color.WHITE);
        netWorth = new JLabel();
        netWorth.setFont(new Font("Arial", Font.PLAIN, 16));
        setNetWorthLabel(Double.toString(u.getTotalAccountValue()));
        profit = new JLabel();
        profit.setFont(new Font("Arial", Font.PLAIN, 16));
        setProfitLabel(Double.toString(u.getTotalGrowthInDollars()));
        funds = new JLabel();
        funds.setFont(new Font("Arial", Font.PLAIN, 16));
        setFundsLabel(Double.toString(u.getBalance()));
        
        // Create and setup Add Funds button
        addFundsButton = new JButton("Add Funds");
        addFundsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        addFundsButton.setMaximumSize(new Dimension(200, 35));
        addFundsButton.setBackground(new Color(46, 204, 113));
        addFundsButton.setForeground(Color.BLACK);
        addFundsButton.setFocusPainted(false);
        addFundsButton.setOpaque(true);
        addFundsButton.addActionListener(e -> showAddFundsDialog());

        // Create and setup Withdraw Funds button
        withdrawFundsButton = new JButton("Withdraw Funds");
        withdrawFundsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        withdrawFundsButton.setMaximumSize(new Dimension(200, 35));
        withdrawFundsButton.setBackground(new Color(231, 76, 60));
        withdrawFundsButton.setForeground(Color.BLACK);
        withdrawFundsButton.setFocusPainted(false);
        withdrawFundsButton.setOpaque(true);
        withdrawFundsButton.addActionListener(e -> showWithdrawFundsDialog());
        
        add(Box.createVerticalStrut(10));
        add(userAccountLabel);
        add(Box.createVerticalStrut(20));
        add(netWorth);
        add(Box.createVerticalStrut(10));
        add(profit);
        add(Box.createVerticalStrut(10));
        add(funds);
        add(Box.createVerticalStrut(20));
        add(addFundsButton);
        add(Box.createVerticalStrut(10));
        add(withdrawFundsButton);
        add(Box.createVerticalStrut(20));
        transactionsPanel = new TransactionsPanel(setup, u);
        add(transactionsPanel);
        setPreferredSize(new Dimension(USER_ACCOUNT_WIDTH, USER_ACCOUNT_HEIGHT));
    }

    @SuppressWarnings("methodlength")
    // method
    private void showAddFundsDialog() {
        String input = JOptionPane.showInputDialog(this,
                "Enter amount to add:",
                "Add Funds",
                JOptionPane.PLAIN_MESSAGE);
        
        if (input != null && !input.trim().isEmpty()) {
            try {
                double amount = Double.parseDouble(input);
                if (amount > 0) {
                    userAccount.deposit(amount);
                    setFundsLabel(Double.toString(userAccount.getBalance()));
                    setNetWorthLabel(Double.toString(userAccount.getTotalAccountValue()));
                    setProfitLabel(Double.toString(userAccount.getTotalGrowthInDollars()));
                    addTransaction("Added $" + String.format("%.2f", amount) + " to account");
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Please enter a positive amount",
                            "Invalid Input",
                            JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid number",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @SuppressWarnings("methodlength")
    
    private void showWithdrawFundsDialog() {
        String input = JOptionPane.showInputDialog(this,
                "Enter amount to withdraw:",
                "Withdraw Funds",
                JOptionPane.PLAIN_MESSAGE);
        
        if (input != null && !input.trim().isEmpty()) {
            try {
                double amount = Double.parseDouble(input);
                if (amount > 0) {
                    if (userAccount.withdraw(amount)) {
                        setFundsLabel(Double.toString(userAccount.getBalance()));
                        setNetWorthLabel(Double.toString(userAccount.getTotalAccountValue()));
                        setProfitLabel(Double.toString(userAccount.getTotalGrowthInDollars()));
                        addTransaction("Withdrew $" + String.format("%.2f", amount) + " from account");
                    } else {
                        JOptionPane.showMessageDialog(this,
                                "Insufficient funds. Available balance: $" 
                                + String.format("%.2f", userAccount.getBalance()),
                                "Insufficient Funds",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Please enter a positive amount",
                            "Invalid Input",
                            JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid number",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void setNetWorthLabel(String netWorth) {
        this.netWorth.setText("Net Worth: $" + netWorth);
    }

    public void setProfitLabel(String profit) {
        double profitValue = Double.parseDouble(profit);
        if (profitValue > 0) {
            this.profit.setText("Profit: +$" + profit);
            this.profit.setForeground(new Color(46, 204, 113));
        } else if (profitValue < 0) {
            this.profit.setText("Loss: -$" + profit.substring(1));
            this.profit.setForeground(new Color(231, 76, 60));
        } else {
            this.profit.setText("Profit: $0.00");
            this.profit.setForeground(Color.GRAY);
        }
    }
 
    public void setFundsLabel(String funds) {
        this.funds.setText("Available Funds: $" + funds);
    }

    public void setTransactionHistoryList(TransactionHistory transactionHistory) {
        transactionsPanel.setTransactionHistoryList(transactionHistory);
    }

    public void addTransaction(String transaction) {
        transactionsPanel.addTransaction(transaction);
    }
}
