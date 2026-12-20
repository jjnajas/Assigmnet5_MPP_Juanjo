package Prob1;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ButtonListener implements ActionListener {
	public void actionPerformed(ActionEvent evt) {
		try {
			RuleSet rules = RuleSetFactory.getRuleSet(CDWindow.this);
			rules.applyRules(CDWindow.this);
			JOptionPane.showMessageDialog(CDWindow.this, "CD data is valid!");
		} catch (RuleException e) {
			JOptionPane.showMessageDialog(CDWindow.this, e.getMessage());
		}
	}
}