package patron_adapter;

import patron_adapter.adaptee.LegacyPayLib;
import patron_adapter.adapter.PaymentAdapter;
import patron_adapter.client.Store;
import patron_adapter.target.PaymentGate;

public class Main {
    static void main(String[] args) {
        System.out.println("Completando pago... ");
        PaymentGate Pasarela01  = new PaymentGate() {
            @Override
            public void processPay(double monto, String moneda) {
                System.out.println("[Pasarela de pago] Pago confirmado: " + monto +" "+moneda);
            }
        };

        Store tienda = new Store(Pasarela01);
        tienda.completePay(200.5, "dolares");
        tienda.completePay(150, "Soles");

        LegacyPayLib legacyLib = new LegacyPayLib();
        PaymentGate adapatadorPago = new PaymentAdapter(legacyLib);

        Store tienda2 = new Store(adapatadorPago);
        tienda2.completePay(40.5, "PEN");
    }
}
