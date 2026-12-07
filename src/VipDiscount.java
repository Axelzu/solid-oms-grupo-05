public class VipDiscount implements DiscountPolicy {
    public boolean appliesTo(String customerType) { return "VIP".equals(customerType); }
    public int percentage() { return 20; }
}
