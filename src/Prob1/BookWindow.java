package Prob1;

class ButtonListener implements ActionListener {
    public void actionPerformed(ActionEvent evt) {
        try {
            RuleSet rules = RuleSetFactory.getRuleSet(BookWindow.this);
            rules.applyRules(BookWindow.this);
            JOptionPane.showMessageDialog(BookWindow.this, "Book data is valid!");
        } catch (RuleException e) {
            JOptionPane.showMessageDialog(BookWindow.this, e.getMessage());
        }
    }
}


