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
    public static final int USER_ACCOUNT_WIDTH = 400;
    public static final int USER_ACCOUNT_HEIGHT = 700;
    private TransactionsPanel transactionsPanel;
    private JButton addFundsButton;
    private UserAccount userAccount;
    private JButton withdrawFundsButton;

    public UserAccountPanel(Setup setup, UserAccount u) {
        setBorder(BorderFactory.createLineBorder(Color.black));
        userAccountLabel = new JLabel("user account");
        netWorth = new JLabel();
        setNetWorthLabel(Double.toString(u.getTotalAccountValue()));
        profit = new JLabel();
        setProfitLabel(Double.toString(u.getTotalGrowthInDollars()));
        funds = new JLabel();
        setFundsLabel(Double.toString(u.getBalance()));
        this.userAccount = u;
        
        // Create and setup Add Funds button
        addFundsButton = new JButton("Add Funds");
        addFundsButton.addActionListener(e -> showAddFundsDialog());

        // Create and setup Withdraw Funds button
        withdrawFundsButton = new JButton("Withdraw Funds");
        withdrawFundsButton.addActionListener(e -> showWithdrawFundsDialog());
        
        add(userAccountLabel);
        add(netWorth);
        add(profit);
        add(funds);
        add(addFundsButton);
        add(withdrawFundsButton);
        setPreferredSize(new Dimension(USER_ACCOUNT_WIDTH, USER_ACCOUNT_HEIGHT));
        this.setup = setup;
        transactionsPanel = new TransactionsPanel(setup, u);
        add(transactionsPanel);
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
        this.profit.setText("Profit: $" + profit);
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
