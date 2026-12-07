import java.util.Arrays;
import java.util.List;

public class DiscountPolicies {
    // Registro de politicas de descuento disponibles.
    // Para agregar una nueva politica, se registra aqui
    public static List<DiscountPolicy> defaults() {
        return Arrays.asList(
            new RegularDiscount(),
            new PremiumDiscount(),
            new VipDiscount()
        );
    }
}
