package ui.tools;

import ui.Setup;
import javax.swing.*;

public class AmountDialog {
    private int amount;
 
    public AmountDialog(Setup setup) {
        amount = Integer.valueOf(JOptionPane.showInputDialog("enter amount: "));
    }
 
    public int getAmount() {
        return amount;
    }
}
