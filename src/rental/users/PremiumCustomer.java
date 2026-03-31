package rental.users;

import rental.interfaces.Discountable;

public class PremiumCustomer extends Customer implements Discountable {

    private final double DISCOUNT_AMOUNT = 0.10;


    @Override
    public double applyDiscount(double totalAmount) {
        return (double) totalAmount * DISCOUNT_AMOUNT;
    }

    public double getDISCOUNT_AMOUNT() {
        return DISCOUNT_AMOUNT;
    }
}
