package patron_adapter.target;

public interface PaymentGate {
    void processPay(double monto, String moneda);
}
