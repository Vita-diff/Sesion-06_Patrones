package patron_bridge.refined_abstraction;

import patron_bridge.abstraction.Reporte;
import patron_bridge.implementor.Exportador;

import java.util.ArrayList;
import java.util.List;

public class ReporteResumen extends Reporte {
    public ReporteResumen(Exportador exportador) {
        super(exportador);
    }

    @Override
    public void generar(List<String> datos) {
        List<String> contenido = new ArrayList<>();

        if (datos == null) {
            contenido.add("No hay ventas registradas");
        } else {
            contenido.add("Total de ventas: " + datos.size());
            contenido.add("Primera venta: " + datos.get(0));
            contenido.add("Última venta: " + datos.get(datos.size() - 1));
        }

        exportador.exportar("Reporte Resumen", contenido);
    }
}
