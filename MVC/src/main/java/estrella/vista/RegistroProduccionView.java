package main.java.estrella.vista;

import main.java.estrella.controlador.CentroLavadoController;
import main.java.estrella.modelo.Funcionario;
import main.java.estrella.modelo.Servicio;
import main.java.estrella.modelo.TipoVehiculo;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;
import java.util.Vector;

public class RegistroProduccionView extends JFrame {
    private CentroLavadoController controller;

    private JTextField txtPlaca;
    private JComboBox<TipoVehiculo> cmbTipoVehiculo;
    private JComboBox<Servicio> cmbServicio;
    private JComboBox<Funcionario> cmbFuncionario;
    private JLabel lblCosto;
    private JButton btnRegistrar;
    private JButton btnVerReportes;

    public RegistroProduccionView() {
        setTitle("Centro de Lavado La Estrella - Registro");
        setSize(400, 350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        inicializarComponentes();
    }
    
    public void setController(CentroLavadoController controller) {
        this.controller = controller;
        cargarDatosIniciales();
    }

    private void inicializarComponentes() {
        int y = 20;
        
        txtPlaca = new JTextField();
        txtPlaca.setBounds(180, y, 180, 25);
        add(txtPlaca);
        y += 35;

        cmbTipoVehiculo = new JComboBox<>(TipoVehiculo.values());
        cmbTipoVehiculo.setBounds(180, y, 180, 25);
        add(cmbTipoVehiculo);
        y += 35;
        
        add(new JLabel("Servicio:")).setBounds(20, y, 150, 20);
        cmbServicio = new JComboBox<>();
        cmbServicio.setBounds(180, y, 180, 25);
        cmbServicio.addActionListener(e -> actualizarCosto());
        add(cmbServicio);
        y += 35;


        add(new JLabel("Funcionario:")).setBounds(20, y, 150, 20);
        cmbFuncionario = new JComboBox<>();
        cmbFuncionario.setBounds(180, y, 180, 25);
        add(cmbFuncionario);
        y += 35;
        

        add(new JLabel("Costo Total:")).setBounds(20, y, 150, 20);
        lblCosto = new JLabel("$0.00");
        lblCosto.setBounds(180, y, 180, 25);
        add(lblCosto);
        y += 35;

        btnRegistrar = new JButton("Registrar Servicio");
        btnRegistrar.setBounds(20, y, 150, 30);
        btnRegistrar.addActionListener(this::registrarServicioAction);
        add(btnRegistrar);
        
        btnVerReportes = new JButton("Ver Reportes");
        btnVerReportes.setBounds(180, y, 150, 30);
        btnVerReportes.addActionListener(e -> controller.abrirVentanaReportes());
        add(btnVerReportes);
    }
    
    private void cargarDatosIniciales() {
        List<Funcionario> funcionarios = controller.obtenerListaFuncionarios();
        for (Funcionario f : funcionarios) {
            cmbFuncionario.addItem(f);
        }
        
        List<Servicio> servicios = controller.obtenerListaServicios();
        for (Servicio s : servicios) {
            cmbServicio.addItem(s);
        }

        cmbTipoVehiculo.addActionListener(e -> actualizarCosto());
        

        actualizarCosto();
    }
    
    private void actualizarCosto() {
        Servicio servicio = (Servicio) cmbServicio.getSelectedItem();
        TipoVehiculo tipoVehiculo = (TipoVehiculo) cmbTipoVehiculo.getSelectedItem();
        
        if (servicio != null && tipoVehiculo != null && controller != null) {
            double costo = controller.calcularCosto(servicio, tipoVehiculo);
            lblCosto.setText(String.format("$%.2f", costo));
        } else {
            lblCosto.setText("$0.00");
        }
    }
    
    private void registrarServicioAction(ActionEvent e) {
        String placa = txtPlaca.getText().trim();
        Servicio servicio = (Servicio) cmbServicio.getSelectedItem();
        Funcionario funcionario = (Funcionario) cmbFuncionario.getSelectedItem();
        TipoVehiculo tipoVehiculo = (TipoVehiculo) cmbTipoVehiculo.getSelectedItem();

        if (placa.isEmpty() || servicio == null || funcionario == null) {
            mostrarMensajeError("Todos los campos deben estar seleccionados.");
            return;
        }

        controller.registrarNuevoServicio(placa, servicio, funcionario, tipoVehiculo);
        txtPlaca.setText(""); 
    }

    public void mostrarGUI() {
        setLocationRelativeTo(null); 
        setVisible(true);
    }

    public void mostrarMensajeExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void mostrarMensajeError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error de Validación", JOptionPane.ERROR_MESSAGE);
    }
}