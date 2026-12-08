public class CreditCardPayment extends Payment {
    // Pago inmediato: cobra el monto completo ahora.
    public long pay(long amountCents) { return amountCents; }
}
