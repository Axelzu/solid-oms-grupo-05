public class PremiumDiscount implements DiscountPolicy {
    public boolean appliesTo(String customerType) { return "PREMIUM".equals(customerType); }
    public int percentage() { return 10; }
}
