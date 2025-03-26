package ui;

import model.Crypto;
import ui.Setup;
import model.Transaction;
import model.TransactionHistory;
import ui.UserAccountPanel;
import ui.CryptoPanel;
 
import javax.swing.*;
import java.util.*;
import java.awt.event.ActionEvent;

public class TransactionsList {
    private Setup setup;
    private static JLabel label;
    private JList<String> transactions;
    private DefaultListModel<String> data;
    private JScrollPane transactionsScrollPane;
 
    public TransactionsList(Setup setup, TransactionsPanel tp, TransactionHistory transactionHistory) {
        data = new DefaultListModel<>();
        transactions = new JList<>(data);
        transactionsScrollPane = new JScrollPane(transactions);
        tp.add(transactionsScrollPane);
    }
 
    public void setTransactionHistoryList(TransactionHistory transactionHistory) {
        data.removeAllElements();

        List<String> transactionStrings = new ArrayList<String>();

        for (Transaction t: transactionHistory.getAllTransactions()) {
            String formattedTransaction = String.format("%s | %s %.3f", t.getCrypto().getSymbol(), t.getType(), 
                        t.getAmount());
            transactionStrings.add(formattedTransaction);         
        }

        for (int i = 0; i < transactionStrings.size(); i++) {
            data.addElement(transactionStrings.get(i));
        }
    }
 
    public void addTransaction(String transaction) {
        data.addElement(transaction);
    }
 
    public void filterTransactions(String text) {
        for (int i = 0; i < data.size(); i++) {
            if (!data.contains(text)) {
                data.removeElement(i);
            }
        }
    }
}
