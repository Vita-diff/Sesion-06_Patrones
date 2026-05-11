package patron_adapter.client;

import patron_adapter.target.PaymentGate;

public class Store {
    private final PaymentGate payment;

    public Store(PaymentGate payment){
        this.payment=payment;
    }

    public void completePay(double monto, String moneda){
        System.out.println("[Store] Procesando pago... " + monto + " "+moneda);
        payment.processPay(monto, moneda);
    }
}
