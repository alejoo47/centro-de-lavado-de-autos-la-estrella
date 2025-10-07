package main.java.estrella.modelo;

import java.time.LocalDate;

public class RegistroProduccion {
    private int idRegistro;
    private LocalDate fecha;
    private String placaVehiculo;
    private Servicio servicio;
    private Funcionario funcionario;
    private TipoVehiculo tipoVehiculo;
    private double costoTotal;

    public RegistroProduccion(int idRegistro, LocalDate fecha, String placaVehiculo, Servicio servicio, Funcionario funcionario, TipoVehiculo tipoVehiculo, double costoTotal) {
        this.idRegistro = idRegistro;
        this.fecha = fecha;
        this.placaVehiculo = placaVehiculo;
        this.servicio = servicio;
        this.funcionario = funcionario;
        this.tipoVehiculo = tipoVehiculo;
        this.costoTotal = costoTotal;
    }

    public LocalDate getFecha() { return fecha; }
    public Servicio getServicio() { return servicio; }
    public Funcionario getFuncionario() { return funcionario; }
    public TipoVehiculo getTipoVehiculo() { return tipoVehiculo; }
    public double getCostoTotal() { return costoTotal; }
}