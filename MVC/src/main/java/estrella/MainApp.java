package main.java.estrella;

import main.java.estrella.modelo.CentroLavadoModel;
import main.java.estrella.controlador.CentroLavadoController;
import main.java.estrella.vista.RegistroProduccionView;
import main.java.estrella.vista.ReportesView;
import javax.swing.SwingUtilities;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("Iniciando aplicación Centro de Lavado La Estrella (Patrón MVC - Swing)...");

        SwingUtilities.invokeLater(() -> {
            CentroLavadoModel model = new CentroLavadoModel();
            
            RegistroProduccionView registroView = new RegistroProduccionView();
            ReportesView reportesView = new ReportesView();
            
            CentroLavadoController controller = new CentroLavadoController(model, registroView, reportesView);
            
            controller.start(); 

        });
    }
}