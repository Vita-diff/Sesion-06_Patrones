package patron_adapter.adaptee;

public class LegacyPayLib {
    public void realizarTransaccion(int centavos, String codigoDivisa){
        System.out.println("[LegacyPayLib] Efectuando pago... "+centavos+ " centavos en "+ codigoDivisa);
    }

}
