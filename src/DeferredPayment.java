public class DeferredPayment extends Payment {
    // Pago diferido: no cobra nada ahora; cumple el contrato devolviendo 0.
    public long pay(long amountCents) { return 0; }
}
