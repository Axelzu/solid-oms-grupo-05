public abstract class Payment {
    // Contrato comun para todas las modalidades de pago:
    // - Precondicion: amountCents es un monto positivo en centavos.
    // - Postcondicion: devuelve el monto cobrado inmediatamente,
    //   siempre entre 0 y amountCents (nunca negativo ni mayor al monto).
    // Pago inmediato: cobra amountCents ahora.
    // Pago diferido: cobra 0 ahora; el saldo se cobra despues.
    public abstract long pay(long amountCents);
}