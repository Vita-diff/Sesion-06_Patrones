package patron_bridge.concrete_implementor;

import patron_bridge.implementor.Exportador;

import java.util.List;

public class ExportadorConsola implements Exportador {

    @Override
    public void exportar(String titulo, List<String> filas) {
        System.out.println("--- "+ titulo + " ---(CONSOLA)");
        for (String fila:filas){
            System.out.println(fila);
        }
        System.out.println("-------------------------------");
    }
}
