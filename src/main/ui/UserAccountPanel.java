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

    // EFFECTS: Creates a new UserAccountPanel with the given setup and user account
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
        
        userAccountLabel = new JLabel("Account Overview");
        userAccountLabel.setFont(new Font("Arial", Font.BOLD, 20));
        userAccountLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JPanel accountInfoPanel = new JPanel();
        accountInfoPanel.setLayout(new GridLayout(3, 1, 0, 10));
        accountInfoPanel.setBackground(Color.WHITE);
        JPanel netWorthPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        netWorthPanel.setBackground(Color.WHITE);
        netWorth = new JLabel();
        netWorth.setFont(new Font("Arial", Font.PLAIN, 16));
        setNetWorthLabel(Double.toString(u.getTotalAccountValue()));
        netWorthPanel.add(netWorth);
        
        JPanel profitPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        profitPanel.setBackground(Color.WHITE);
        profit = new JLabel();
        profit.setFont(new Font("Arial", Font.PLAIN, 16));
        setProfitLabel(Double.toString(u.getTotalGrowthInDollars()));
        profitPanel.add(profit);
        
        JPanel fundsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        fundsPanel.setBackground(Color.WHITE);
        funds = new JLabel();
        funds.setFont(new Font("Arial", Font.PLAIN, 16));
        setFundsLabel(Double.toString(u.getBalance()));
        fundsPanel.add(funds);
        
        accountInfoPanel.add(netWorthPanel);
        accountInfoPanel.add(profitPanel);
        accountInfoPanel.add(fundsPanel);
        
        addFundsButton = new JButton("Add Funds");
        addFundsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        addFundsButton.setMaximumSize(new Dimension(200, 35));
        addFundsButton.setBackground(new Color(46, 204, 113));
        addFundsButton.setForeground(Color.BLACK);
        addFundsButton.setFocusPainted(false);
        addFundsButton.setOpaque(true);
        addFundsButton.addActionListener(e -> showAddFundsDialog());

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
        add(accountInfoPanel);
        add(Box.createVerticalStrut(20));
        add(addFundsButton);
        add(Box.createVerticalStrut(10));
        add(withdrawFundsButton);
        add(Box.createVerticalStrut(20));
        transactionsPanel = new TransactionsPanel(setup, u);
        add(transactionsPanel);
        setPreferredSize(new Dimension(USER_ACCOUNT_WIDTH, USER_ACCOUNT_HEIGHT));
    }

    // REQUIRES: userAccount != null
    // MODIFIES: userAccount, this
    // EFFECTS: If a valid amount is entered, adds the funds to the account and updates the display.
    // If an invalid amount is entered, shows an error message.
    @SuppressWarnings("methodlength")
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
                    addTransaction("Added $" + String.format("%.3f", amount) + " to account");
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

    // MODIFIES: userAccount, this
    // EFFECTS: If a valid amount is entered and sufficient funds are available, withdraws the funds
    // from the account and updates the display. If insufficient funds or invalid amount,
    // shows an error message.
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
                        addTransaction("Withdrew $" + String.format("%.3f", amount) + " from account");
                    } else {
                        JOptionPane.showMessageDialog(this,
                                "Insufficient funds. Available balance: $" 
                                + String.format("%.3f", userAccount.getBalance()),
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

    // MODIFIES: this
    // EFFECTS: Updates the net worth label with the formatted value
    public void setNetWorthLabel(String netWorth) {
        this.netWorth.setText("Net Worth: $" + String.format("%.3f", Double.parseDouble(netWorth)));
    }

    // MODIFIES: this
    // EFFECTS: Updates the profit/loss label with the formatted value and appropriate color
    public void setProfitLabel(String profit) {
        double profitValue = Double.parseDouble(profit);
        if (profitValue > 0) {
            this.profit.setText("Profit: +$" + String.format("%.3f", profitValue));
            this.profit.setForeground(new Color(46, 204, 113));
        } else if (profitValue < 0) {
            this.profit.setText("Loss: -$" + String.format("%.3f", -profitValue));
            this.profit.setForeground(new Color(231, 76, 60));
        } else {
            this.profit.setText("Profit: $0.000");
            this.profit.setForeground(Color.GRAY);
        }
    }
 
    // MODIFIES: this
    // EFFECTS: Updates the available funds label with the formatted value
    public void setFundsLabel(String funds) {
        this.funds.setText("Available Funds: $" + String.format("%.3f", Double.parseDouble(funds)));
    }

    // MODIFIES: transactionsPanel
    // EFFECTS: Updates the transaction history display with the new history
    public void setTransactionHistoryList(TransactionHistory transactionHistory) {
        transactionsPanel.setTransactionHistoryList(transactionHistory);
    }

    // MODIFIES: transactionsPanel
    // EFFECTS: Adds the new transaction to the transaction history display
    public void addTransaction(String transaction) {
        transactionsPanel.addTransaction(transaction);
    }
}
