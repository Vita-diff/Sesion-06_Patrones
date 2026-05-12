package patron_bridge.refined_abstraction;

import patron_bridge.abstraction.Reporte;
import patron_bridge.implementor.Exportador;

import java.util.ArrayList;
import java.util.List;

public class ReporteDetallado extends Reporte {
    public ReporteDetallado(Exportador exportador) {
        super(exportador);
    }

    @Override
    public void generar(List<String> datos) {
        List<String> contenido = new ArrayList<>();

        if (datos == null) {
            contenido.add("No hay datos registrados.");
        } else {
            for (int i = 0; i < datos.size(); i++) {
                contenido.add((i + 1) + ". " + datos.get(i));
            }
        }
        exportador.exportar("Reporte Detallado", contenido);
    }
}
