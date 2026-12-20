package Prob1
;

import java.awt.Component;

/**
 * Rules:
 *  1. All fields must be nonempty
 *  2. Price must be a floating point number with two decimal places
 *  3. Price must be a number greater than 0.49.
 */
public class CDRuleSet implements RuleSet {

    private CDWindow cd;

    @Override
    public void applyRules(Component ob) throws RuleException {
        cd = (CDWindow) ob;
        nonemptyRule();
        priceFormatRule();
        priceValueRule();
    }

    private void nonemptyRule() throws RuleException {
        if (cd.getArtistValue().trim().isEmpty()
                || cd.getTitleValue().trim().isEmpty()
                || cd.getPriceValue().trim().isEmpty()) {
            throw new RuleException("All fields must be non-empty!");
        }
    }

    private void priceFormatRule() throws RuleException {
        String priceStr = cd.getPriceValue().trim();
        if (!priceStr.matches("\\d+\\.\\d{2}")) {
            throw new RuleException("Price must be a floating point number with two decimal places");
        }
    }

    private void priceValueRule() throws RuleException {
        String priceStr = cd.getPriceValue().trim();
        double price = Double.parseDouble(priceStr);
        if (price <= 0.49) {
            throw new RuleException("Price must be a number greater than 0.49");
        }
    }
}
