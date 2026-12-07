import java.util.List;

public class DiscountCalculator {
    private final List<DiscountPolicy> policies = DiscountPolicies.defaults();

    public long finalAmount(Order order) {
        int percentage = 0; 
        for (DiscountPolicy policy : policies) {
            if (policy.appliesTo(order.getCustomerType())) {
                percentage = policy.percentage();
                break;
            }
        }
        return order.getTotalCents() - order.getTotalCents() * percentage / 100;
    }
}
