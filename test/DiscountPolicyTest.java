public class DiscountPolicyTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }
    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();
        check("REGULAR $100 -> $95", calculator.finalAmount(new Order("D1", 10000, "REGULAR")) == 9500);
        check("PREMIUM $100 -> $90", calculator.finalAmount(new Order("D2", 10000, "PREMIUM")) == 9000);
        check("OTHER $100 -> $100", calculator.finalAmount(new Order("D3", 10000, "OTHER")) == 10000);
        check("VIP $100 -> $80", calculator.finalAmount(new Order("D4", 10000, "VIP")) == 8000);
        System.out.println("Passed: " + passed);
    }
}
