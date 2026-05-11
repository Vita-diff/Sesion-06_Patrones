package patron_adapter.adapter;

import patron_adapter.adaptee.LegacyPayLib;
import patron_adapter.target.PaymentGate;

public class PaymentAdapter implements PaymentGate {
    private final LegacyPayLib legacyLib;

    public PaymentAdapter(LegacyPayLib legacyLib){
        this.legacyLib=legacyLib;
    }


    @Override
    public void processPay(double monto, String moneda) {
        int centavos = (int) Math.round(monto*100);
        System.out.println("[PaymentAdapter] Adaptando método de pago");
        System.out.println("[PaymentAdapter] Soles: " + monto);
        System.out.println("[PaymentAdapter] Centavos: " + centavos);
        monto = centavos;
        System.out.println("[PaymentAdapter] Pago adaptado: " + monto+ " " + moneda);
        legacyLib.realizarTransaccion((int)monto, moneda);
    }
}
