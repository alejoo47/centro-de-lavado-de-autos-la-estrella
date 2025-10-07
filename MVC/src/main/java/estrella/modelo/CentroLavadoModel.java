package main.java.estrella.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CentroLavadoModel {
    private List<RegistroProduccion> registros;
    private Map<String, Map<TipoVehiculo, Double>> tarifas; 

    public CentroLavadoModel() {
        this.registros = new ArrayList<>();
        this.tarifas = new HashMap<>();
        cargarTarifasIniciales();
        cargarDatosPrueba();
    }

    private void cargarTarifasIniciales() {
        Map<TipoVehiculo, Double> basico = new HashMap<>();
        basico.put(TipoVehiculo.AUTOMOVIL, 25.0);
        basico.put(TipoVehiculo.CAMIONETA, 35.0);
        tarifas.put("Lavado Básico", basico);

        Map<TipoVehiculo, Double> especial = new HashMap<>();
        especial.put(TipoVehiculo.AUTOMOVIL, 60.0);
        especial.put(TipoVehiculo.CAMIONETA, 85.0);
        tarifas.put("Lavado Especial", especial);
        
        Map<TipoVehiculo, Double> desinfeccionBasica = new HashMap<>();
        desinfeccionBasica.put(TipoVehiculo.AUTOMOVIL, 30.0);
        desinfeccionBasica.put(TipoVehiculo.CAMIONETA, 35.0);
        tarifas.put("Desinfección Básica", desinfeccionBasica);

        Map<TipoVehiculo, Double> desinfeccionAvanzada = new HashMap<>();
        desinfeccionAvanzada.put(TipoVehiculo.AUTOMOVIL, 70.0);
        desinfeccionAvanzada.put(TipoVehiculo.CAMIONETA, 90.0);
        tarifas.put("Desinfección Avanzada", desinfeccionAvanzada);

        Map<TipoVehiculo, Double> combo1 = new HashMap<>();
        combo1.put(TipoVehiculo.AUTOMOVIL, 90.0);
        combo1.put(TipoVehiculo.CAMIONETA, 120.0);
        tarifas.put("Combo 1", combo1);

        Map<TipoVehiculo, Double> combo2 = new HashMap<>();
        combo2.put(TipoVehiculo.AUTOMOVIL, 120.0);
        combo2.put(TipoVehiculo.CAMIONETA, 150.0);
        tarifas.put("Combo 2", combo2);
        
        Map<TipoVehiculo, Double> combo3 = new HashMap<>();
        combo3.put(TipoVehiculo.AUTOMOVIL, 250.0);
        combo3.put(TipoVehiculo.CAMIONETA, 350.0);
        tarifas.put("Combo 3", combo3);
    }
    
    private void cargarDatosPrueba() {
        Funcionario f1 = new Funcionario(1, "Ana Pérez");
        Funcionario f2 = new Funcionario(2, "Luis Gómez");
        
        List<Servicio> servicios = obtenerServicios(); 
        
        registrarServicioInterno("ABC123", servicios.get(0), f1, TipoVehiculo.AUTOMOVIL, LocalDate.now());
        registrarServicioInterno("XYZ456", servicios.get(4), f2, TipoVehiculo.CAMIONETA, LocalDate.now());
        registrarServicioInterno("DEF789", servicios.get(1), f1, TipoVehiculo.CAMIONETA, LocalDate.now().minusDays(1));
        registrarServicioInterno("GHI012", servicios.get(2), f2, TipoVehiculo.AUTOMOVIL, LocalDate.now().minusDays(2));
    }
    
    private void registrarServicioInterno(String placa, Servicio servicio, Funcionario funcionario, TipoVehiculo tipoVehiculo, LocalDate fecha) {
        double costo = calcularCostoServicio(servicio, tipoVehiculo);
        int nuevoId = registros.size() + 1;
        RegistroProduccion nuevoRegistro = new RegistroProduccion(nuevoId, fecha, placa, servicio, funcionario, tipoVehiculo, costo);
        registros.add(nuevoRegistro);
    }

    public void registrarServicio(String placa, Servicio servicio, Funcionario funcionario, TipoVehiculo tipoVehiculo, LocalDate fecha) {
        registrarServicioInterno(placa, servicio, funcionario, tipoVehiculo, fecha);
        System.out.println("Servicio registrado: " + servicio.getNombre() + " por Funcionario: " + funcionario.getNombre());
    }

    public double calcularCostoServicio(Servicio servicio, TipoVehiculo tipoVehiculo) {
        Map<TipoVehiculo, Double> costosPorTipo = tarifas.get(servicio.getNombre());
        if (costosPorTipo != null && costosPorTipo.containsKey(tipoVehiculo)) {
            return costosPorTipo.get(tipoVehiculo);
        }
        return 0.0;
    }

    public Map<String, Double> obtenerProduccionPorServicio(LocalDate inicio, LocalDate fin) {
        return registros.stream()
                .filter(r -> !r.getFecha().isBefore(inicio) && !r.getFecha().isAfter(fin))
                .collect(Collectors.groupingBy(
                    r -> r.getServicio().getNombre(),
                    Collectors.summingDouble(RegistroProduccion::getCostoTotal)
                ));
    }

    public Map<String, Double> obtenerProduccionPorFuncionario(LocalDate inicio, LocalDate fin) {
        return registros.stream()
                .filter(r -> !r.getFecha().isBefore(inicio) && !r.getFecha().isAfter(fin))
                .collect(Collectors.groupingBy(
                    r -> r.getFuncionario().getNombre(),
                    Collectors.summingDouble(RegistroProduccion::getCostoTotal)
                ));
    }
    
    public Map<LocalDate, Double> obtenerProduccionPorFecha(LocalDate inicio, LocalDate fin) {
        return registros.stream()
                .filter(r -> !r.getFecha().isBefore(inicio) && !r.getFecha().isAfter(fin))
                .collect(Collectors.groupingBy(
                    RegistroProduccion::getFecha,
                    Collectors.summingDouble(RegistroProduccion::getCostoTotal)
                ));
    }
    
    public List<Funcionario> obtenerFuncionarios() { 
        List<Funcionario> lista = new ArrayList<>();
        lista.add(new Funcionario(1, "Ana Pérez"));
        lista.add(new Funcionario(2, "Luis Gómez"));
        lista.add(new Funcionario(3, "Carlos Rey"));
        return lista;
    }
    
    public List<Servicio> obtenerServicios() {
        List<Servicio> lista = new ArrayList<>();
        lista.add(new Servicio(1, "Lavado Básico"));
        lista.add(new Servicio(2, "Lavado Especial"));
        lista.add(new Servicio(3, "Desinfección Básica"));
        lista.add(new Servicio(4, "Desinfección Avanzada"));
        lista.add(new Servicio(5, "Combo 1"));
        lista.add(new Servicio(6, "Combo 2"));
        lista.add(new Servicio(7, "Combo 3"));
        return lista;
    }
}