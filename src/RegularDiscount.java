public class RegularDiscount implements DiscountPolicy {
    public boolean appliesTo(String customerType) { return "REGULAR".equals(customerType); }
    public int percentage() { return 5; }
}
