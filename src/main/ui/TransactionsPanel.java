package ui;

import model.UserAccount;
import ui.Setup;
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
    private TransactionsList transactionsList;
    public static final int TRANSACTIONS_WIDTH = 300;
    public static final int TRANSACTIONS_HEIGHT = 300;
    private Filter filter;
 
    public TransactionsPanel(Setup setup, UserAccount u) {
        setBorder(BorderFactory.createLineBorder(Color.black));
        setPreferredSize(new Dimension(TRANSACTIONS_WIDTH, TRANSACTIONS_HEIGHT));
        this.setup = setup;
        transactionsLabel = new JLabel("Past Transactions");
        add(transactionsLabel);
        transactionsList = new TransactionsList(setup, this, u.getTransactionHistory());
    }
 
    public void setTransactionHistoryList(TransactionHistory transactionHistory) {
        transactionsList.setTransactionHistoryList(transactionHistory);
    }
 
    public void addTransaction(String transaction) {
        transactionsList.addTransaction(transaction);
    }
}
