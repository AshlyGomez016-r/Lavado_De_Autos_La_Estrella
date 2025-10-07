import java.util.*;
import java.util.stream.Collectors;

public class CentroLavadoModel {
    private List<Empleado> empleados;
    private List<Servicio> servicios;
    private List<RegistroProduccion> registros;
    private int nextRegistroId;

    public CentroLavadoModel() {
        this.empleados = new ArrayList<>();
        this.servicios = new ArrayList<>();
        this.registros = new ArrayList<>();
        this.nextRegistroId = 1;
        inicializarDatos();
    }

    private void inicializarDatos() {
        // Inicializar empleados
        empleados.add(new Empleado(1, "Juan Pérez", "12345678"));
        empleados.add(new Empleado(2, "María García", "87654321"));
        empleados.add(new Empleado(3, "Carlos López", "11223344"));

        // Inicializar servicios
        for (TipoServicio tipo : TipoServicio.values()) {
            servicios.add(new Servicio(tipo, obtenerDescripcionServicio(tipo)));
        }
    }

    private String obtenerDescripcionServicio(TipoServicio tipo) {
        switch (tipo) {
            case LAVADO_BASICO: return "Lavado exterior, lavado interior y aspirada";
            case LAVADO_ESPECIAL: return "Lavado básico más polichado con máquina y ceras de calidad";
            case DESINFECCION_BASICA: return "Desinfección con máquina generadora de ozono";
            case DESINFECCION_AVANZADA: return "Desinfección básica + limpieza interior con máquina de vapor";
            case COMBO_1: return "Lavado, polichado y desengrasante por debajo";
            case COMBO_2: return "Combo 1 + grafitado de chasis";
            case COMBO_3: return "Combo 2 + tapicería (desmontado de sillas)";
            default: return "";
        }
    }

    // Métodos para gestionar registros
    public void agregarRegistro(RegistroProduccion registro) {
        registro = new RegistroProduccion(nextRegistroId++, registro.getFecha(),
                registro.getEmpleado(), registro.getServicio(),
                registro.getTipoVehiculo(), registro.getPlacaVehiculo());
        registros.add(registro);
    }

    public List<RegistroProduccion> getRegistros() {
        return new ArrayList<>(registros);
    }

    public List<Empleado> getEmpleados() {
        return new ArrayList<>(empleados);
    }

    public List<Servicio> getServicios() {
        return new ArrayList<>(servicios);
    }

    // Métodos de consulta
    public List<RegistroProduccion> getProduccionPorTipoServicio(TipoServicio tipoServicio) {
        return registros.stream()
                .filter(r -> r.getServicio().getTipo() == tipoServicio)
                .collect(Collectors.toList());
    }

    public List<RegistroProduccion> getProduccionPorEmpleado(Empleado empleado) {
        return registros.stream()
                .filter(r -> r.getEmpleado().getId() == empleado.getId())
                .collect(Collectors.toList());
    }

    public List<RegistroProduccion> getProduccionPorRangoFechas(Date desde, Date hasta) {
        return registros.stream()
                .filter(r -> !r.getFecha().before(desde) && !r.getFecha().after(hasta))
                .collect(Collectors.toList());
    }

    public Map<TipoServicio, Double> getResumenPorTipoServicio() {
        return registros.stream()
                .collect(Collectors.groupingBy(
                        r -> r.getServicio().getTipo(),
                        Collectors.summingDouble(RegistroProduccion::getValor)
                ));
    }

    public Map<Empleado, Double> getResumenPorEmpleado() {
        return registros.stream()
                .collect(Collectors.groupingBy(
                        RegistroProduccion::getEmpleado,
                        Collectors.summingDouble(RegistroProduccion::getValor)
                ));
    }
}