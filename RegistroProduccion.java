import java.util.Date;

public class RegistroProduccion {
    private int id;
    private Date fecha;
    private Empleado empleado;
    private Servicio servicio;
    private TipoVehiculo tipoVehiculo;
    private String placaVehiculo;
    private double valor;

    public RegistroProduccion(int id, Date fecha, Empleado empleado,
                              Servicio servicio, TipoVehiculo tipoVehiculo,
                              String placaVehiculo) {
        this.id = id;
        this.fecha = fecha;
        this.empleado = empleado;
        this.servicio = servicio;
        this.tipoVehiculo = tipoVehiculo;
        this.placaVehiculo = placaVehiculo;
        this.valor = servicio.getPrecio(tipoVehiculo);
    }

    // Getters y Setters
    public int getId() { return id; }
    public Date getFecha() { return fecha; }
    public Empleado getEmpleado() { return empleado; }
    public Servicio getServicio() { return servicio; }
    public TipoVehiculo getTipoVehiculo() { return tipoVehiculo; }
    public String getPlacaVehiculo() { return placaVehiculo; }
    public double getValor() { return valor; }
}