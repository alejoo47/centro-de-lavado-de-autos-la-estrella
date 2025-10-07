package main.java.estrella.controlador;

import main.java.estrella.modelo.CentroLavadoModel;
import main.java.estrella.modelo.Funcionario;
import main.java.estrella.modelo.Servicio;
import main.java.estrella.modelo.TipoVehiculo;
import main.java.estrella.vista.RegistroProduccionView;
import main.java.estrella.vista.ReportesView;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class CentroLavadoController {
    private CentroLavadoModel model;
    private RegistroProduccionView registroView;
    private ReportesView reportesView;

    public CentroLavadoController(CentroLavadoModel model, RegistroProduccionView registroView, ReportesView reportesView) {
        this.model = model;
        this.registroView = registroView;
        this.reportesView = reportesView;
        
        this.registroView.setController(this);
        this.reportesView.setController(this);
    }
    
    public double calcularCosto(Servicio servicio, TipoVehiculo tipoVehiculo) {
        return model.calcularCostoServicio(servicio, tipoVehiculo);
    }

    public void registrarNuevoServicio(String placa, Servicio servicio, Funcionario funcionario, TipoVehiculo tipoVehiculo) {
        if (placa == null || servicio == null || placa.isEmpty()) {
             registroView.mostrarMensajeError("Datos incompletos para el registro.");
             return;
        }
        
        model.registrarServicio(placa, servicio, funcionario, tipoVehiculo, LocalDate.now());
        registroView.mostrarMensajeExito("Servicio registrado exitosamente!");
    }
    
    public void mostrarReporteProduccionPorServicio(LocalDate inicio, LocalDate fin) {
        Map<String, Double> reporte = model.obtenerProduccionPorServicio(inicio, fin);
        reportesView.mostrarReporte("Producción por Tipo de Servicio", reporte); 
    }
    
    public void mostrarReporteProduccionPorFuncionario(LocalDate inicio, LocalDate fin) {
        Map<String, Double> reporte = model.obtenerProduccionPorFuncionario(inicio, fin);
        reportesView.mostrarReporte("Producción por Funcionario", reporte);
    }

    public void mostrarReporteProduccionPorFecha(LocalDate inicio, LocalDate fin) {
        Map<LocalDate, Double> reporte = model.obtenerProduccionPorFecha(inicio, fin);
        reportesView.mostrarReporteFechas("Producción por Rango de Fecha", reporte);
    }
    
    public List<Funcionario> obtenerListaFuncionarios() { return model.obtenerFuncionarios(); }
    public List<Servicio> obtenerListaServicios() { return model.obtenerServicios(); }

    public void start() {
        registroView.mostrarGUI();
    }
    
    public void abrirVentanaReportes() {
        reportesView.mostrarGUI();
    }
}