package ui;

import model.UserAccount;
import ui.Setup;
import model.Transaction;
import model.TransactionHistory;
import ui.UserAccountPanel;
import ui.CryptoMarketSimulator;
 
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TransactionsPanel extends JPanel {
    private Setup setup;
    private CryptoMarketSimulator cms;
    private static JLabel transactionsLabel;
    private JList<String> transactionsList;
    private DefaultListModel<String> listModel;
    private Filter filter;
    private static final int TRANSACTIONS_WIDTH = 250;
    private static final int TRANSACTIONS_HEIGHT = 300;
 
    @SuppressWarnings("methodlength")
    public TransactionsPanel(Setup setup, UserAccount u) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        setBackground(Color.WHITE);
        this.setup = setup;
        transactionsLabel = new JLabel("Transaction History");
        transactionsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        transactionsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Transactions List
        listModel = new DefaultListModel<>();
        transactionsList = new JList<>(listModel);
        transactionsList.setFont(new Font("Arial", Font.PLAIN, 12));
        transactionsList.setBackground(Color.WHITE);
        transactionsList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Scroll pane for transactions
        JScrollPane scrollPane = new JScrollPane(transactionsList);
        scrollPane.setPreferredSize(new Dimension(TRANSACTIONS_WIDTH, TRANSACTIONS_HEIGHT));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setBackground(Color.WHITE);
        
        // Add components with spacing
        add(Box.createVerticalStrut(10));
        add(transactionsLabel);
        add(Box.createVerticalStrut(10));
        add(scrollPane);
        
        setPreferredSize(new Dimension(TRANSACTIONS_WIDTH, TRANSACTIONS_HEIGHT));
    }
 
    public void setTransactionHistoryList(TransactionHistory transactionHistory) {
        listModel.clear();
        for (Transaction transaction : transactionHistory.getAllTransactions()) {
            String action = transaction.getType().equals("buy") ? "Bought" : "Sold";
            String symbol = transaction.getCrypto().getSymbol();
            double amount = transaction.getAmount();
            double price = transaction.getCrypto().getPrice();
            String transactionString = String.format("%s %.4f %s at $%.2f", action, amount, symbol, price);
            listModel.addElement(transactionString);
        }
    }
 
    public void addTransaction(String transaction) {
        listModel.add(0, transaction);
    }
}
