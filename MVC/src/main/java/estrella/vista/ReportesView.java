package main.java.estrella.vista;

import main.java.estrella.controlador.CentroLavadoController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.Map;

public class ReportesView extends JFrame {
    private CentroLavadoController controller;
    private JTextArea areaReporte;
    private JTable tablaReporte;
    private DefaultTableModel tableModel;

    public ReportesView() {
        setTitle("Reportes de Producción");
        setSize(600, 450);
        setLayout(new BorderLayout());
        
        inicializarComponentes();
    }

    public void setController(CentroLavadoController controller) {
        this.controller = controller;
    }
    
    private void inicializarComponentes() {
        JPanel panelBotones = new JPanel(new GridLayout(1, 3, 10, 10));
        
        JButton btnServicio = new JButton("Producción por Servicio");
        JButton btnFuncionario = new JButton("Producción por Funcionario");
        JButton btnFecha = new JButton("Producción por Fecha");
        
        LocalDate inicio = LocalDate.now().minusDays(7);
        LocalDate fin = LocalDate.now();

        btnServicio.addActionListener(e -> controller.mostrarReporteProduccionPorServicio(inicio, fin));
        btnFuncionario.addActionListener(e -> controller.mostrarReporteProduccionPorFuncionario(inicio, fin));
        btnFecha.addActionListener(e -> controller.mostrarReporteProduccionPorFecha(inicio, fin));
        
        panelBotones.add(btnServicio);
        panelBotones.add(btnFuncionario);
        panelBotones.add(btnFecha);

        tableModel = new DefaultTableModel(new String[]{"Clave", "Total Generado ($)"}, 0);
        tablaReporte = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tablaReporte);

        add(panelBotones, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    public void mostrarGUI() {
        setLocationRelativeTo(null); 
        setVisible(true);
    }

    private void limpiarTabla(String[] columnas) {
        tableModel.setRowCount(0);
        tableModel.setColumnIdentifiers(columnas);
    }

    public void mostrarReporte(String titulo, Map<String, Double> datos) {
        limpiarTabla(new String[]{"Clave: " + titulo, "Total Generado ($)"});
        
        if (datos.isEmpty()) {
            tableModel.addRow(new Object[]{"No hay datos en el rango seleccionado.", ""});
        } else {
            datos.forEach((key, value) -> 
                tableModel.addRow(new Object[]{key, String.format("%.2f", value)})
            );
        }
        setTitle("Reportes de Producción - " + titulo);
    }
    
    public void mostrarReporteFechas(String titulo, Map<LocalDate, Double> datos) {
        limpiarTabla(new String[]{"Fecha", "Total Generado ($)"});
        
        if (datos.isEmpty()) {
            tableModel.addRow(new Object[]{"No hay datos en el rango seleccionado.", ""});
        } else {
            datos.forEach((key, value) -> 
                tableModel.addRow(new Object[]{key.toString(), String.format("%.2f", value)})
            );
        }
        setTitle("Reportes de Producción - " + titulo);
    }
    
    public void mostrarMensajeExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void mostrarMensajeError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error de Reporte", JOptionPane.ERROR_MESSAGE);
    }
}