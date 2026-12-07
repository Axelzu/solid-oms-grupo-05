public interface DiscountPolicy {
    boolean appliesTo(String customerType);
    int percentage();
}
