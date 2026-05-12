package patron_bridge.concrete_implementor;

import patron_bridge.implementor.Exportador;

import java.util.List;

public class ExportadorArchivo implements Exportador {

    @Override
    public void exportar(String titulo, List<String> filas) {
        System.out.println("[EXPORTADOR ARCHIVO] Generando reporte en txt...");
        String nombreArchivo = titulo.replaceAll("\\s+", "_") + ".txt";
        System.out.println("[EXPORTADOR ARCHIVO] " + nombreArchivo+ " guardado exitosamente.");

    }
}
