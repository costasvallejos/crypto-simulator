package ui;

import model.UserAccount;
import ui.Setup;
import model.Transaction;
import model.TransactionHistory;
import ui.UserAccountPanel;
import ui.CryptoMarketSimulator;
import model.Crypto;
import model.CryptoMarket;
 
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashSet;
import java.util.Set;
import java.util.Enumeration;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;

public class TransactionsPanel extends JPanel {
    private Setup setup;
    private CryptoMarketSimulator cms;
    private static JLabel transactionsLabel;
    private JList<String> transactionsList;
    private DefaultListModel<String> listModel;
    private JPanel filterPanel;
    private ButtonGroup filterGroup;
    private JRadioButton allButton;
    private static final int TRANSACTIONS_WIDTH = 250;
    private static final int TRANSACTIONS_HEIGHT = 300;
    private TransactionHistory currentHistory;
 
    @SuppressWarnings("methodlength")
    public TransactionsPanel(Setup setup, UserAccount u) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        setBackground(Color.WHITE);
        this.setup = setup;
        this.currentHistory = u.getTransactionHistory();
        transactionsLabel = new JLabel("Transaction History");
        transactionsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        transactionsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

                // Create filter panel
        filterPanel = new JPanel();
        filterPanel.setLayout(new BoxLayout(filterPanel, BoxLayout.Y_AXIS));
        filterPanel.setBackground(Color.WHITE);
        
        // Create radio button group
        filterGroup = new ButtonGroup();
        allButton = new JRadioButton("All Cryptocurrencies");
        allButton.setSelected(true);
        allButton.setFont(new Font("Arial", Font.PLAIN, 12));
        allButton.addActionListener(e -> filterTransactions());
        filterGroup.add(allButton);
        filterPanel.add(allButton);
        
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
        add(filterPanel);
        add(Box.createVerticalStrut(10));
        add(scrollPane);
        
        setPreferredSize(new Dimension(TRANSACTIONS_WIDTH, TRANSACTIONS_HEIGHT));
        updateFilterOptions(currentHistory);
        filterTransactions();
    }
 
    public void setTransactionHistoryList(TransactionHistory transactionHistory) {
        this.currentHistory = transactionHistory;
        updateFilterOptions(transactionHistory);
        filterTransactions();
    }
    
    private void updateFilterOptions(TransactionHistory transactionHistory) {
        
        if (transactionHistory == null) {
            return;
        }
        
        // Get unique cryptocurrency symbols
        Set<String> symbols = new HashSet<>();
        for (Transaction transaction : transactionHistory.getAllTransactions()) {
            symbols.add(transaction.getCrypto().getSymbol());
        }
        
        // Remove all radio buttons except "All"
        while (filterPanel.getComponentCount() > 1) {
            filterPanel.remove(1);
        }
        
        // Add radio buttons for each cryptocurrency
        for (String symbol : symbols) {
            JRadioButton button = new JRadioButton(symbol);
            button.setFont(new Font("Arial", Font.PLAIN, 12));
            button.addActionListener(e -> filterTransactions());
            filterGroup.add(button);
            filterPanel.add(button);
        }
        
        // Revalidate and repaint the filter panel
        filterPanel.revalidate();
        filterPanel.repaint();
    }
    
    private void filterTransactions() {
        if (currentHistory == null) {
            return;
        }
        
        listModel.clear();
        
        String selectedSymbol = null;
        
        // Get the selected radio button
        for (Enumeration<AbstractButton> buttons = filterGroup.getElements(); buttons.hasMoreElements();) {
            AbstractButton button = buttons.nextElement();
            if (button.isSelected()) {
                selectedSymbol = button.getText();
                break;
            }
        }
        
        // Filter transactions
        for (Transaction transaction : currentHistory.getAllTransactions()) {
            if (selectedSymbol.equals("All Cryptocurrencies") 
                    || transaction.getCrypto().getSymbol().equals(selectedSymbol)) {
                String action = transaction.getType().equals("buy") ? "Bought" : "Sold";
                String symbol = transaction.getCrypto().getSymbol();
                double amount = transaction.getAmount();
                double price = transaction.getCrypto().getPrice();
                String transactionString = String.format("%s %.4f %s at $%.3f", action, amount, symbol, price);
                listModel.addElement(transactionString);
            }
        }
    }
 
    public void addTransaction(String transaction) {
        currentHistory = setup.getUserAccount().getTransactionHistory();
        
        // Update filter options and apply current filter
        updateFilterOptions(currentHistory);
        filterTransactions();
    }
}
