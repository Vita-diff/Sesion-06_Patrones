package patron_bridge;

import patron_bridge.abstraction.Reporte;
import patron_bridge.concrete_implementor.ExportadorArchivo;
import patron_bridge.concrete_implementor.ExportadorConsola;
import patron_bridge.implementor.Exportador;
import patron_bridge.refined_abstraction.ReporteDetallado;
import patron_bridge.refined_abstraction.ReporteResumen;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static List<String> obtenerDatosDePrueba() {
        return Arrays.asList(
                "Venta 001 - Paracetamol 500mg - S/ 10",
                "Venta 002 - Ibuprofeno 400mg - S/ 8",
                "Venta 003 - Vitamina C 1g - S/ 15",
                "Venta 004 - Jarabe para la Tos - S/ 20",
                "Venta 005 - Alcohol 70% 500ml - S/ 12"
        );
    }

    public static void main(String[] args) {
        List<String> ventas = obtenerDatosDePrueba();

        Exportador consola = new ExportadorConsola();
        Exportador archivo = new ExportadorArchivo();

        //Reporte resumen en consola
        Reporte resumenConsola = new ReporteResumen(consola);
        resumenConsola.generar(ventas);

        //Reporte resumen en archivo
        Reporte resumenArchivo = new ReporteResumen(archivo);
        resumenArchivo.generar(ventas);

        //Reporte detallado en consola
        Reporte detalladoConsola = new ReporteDetallado(consola);
        detalladoConsola.generar(ventas);

        //Reporte detallado en archivo
        Reporte detalladoArchivo = new ReporteDetallado(archivo);
        detalladoArchivo.generar(ventas);
    }
}
