import java.util.HashMap;
import java.util.Map;

public class Servicio {
    private TipoServicio tipo;
    private String descripcion;
    private Map<TipoVehiculo, Double> precios;

    public Servicio(TipoServicio tipo, String descripcion) {
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.precios = new HashMap<>();
        inicializarPrecios();
    }

    private void inicializarPrecios() {
        switch (tipo) {
            case LAVADO_BASICO:
                precios.put(TipoVehiculo.AUTOMOVIL, 25000.0);
                precios.put(TipoVehiculo.CAMIONETA, 30000.0);
                break;
            case LAVADO_ESPECIAL:
                precios.put(TipoVehiculo.AUTOMOVIL, 50000.0);
                precios.put(TipoVehiculo.CAMIONETA, 60000.0);
                break;
            case DESINFECCION_BASICA:
                precios.put(TipoVehiculo.AUTOMOVIL, 35000.0);
                precios.put(TipoVehiculo.CAMIONETA, 45000.0);
                break;
            case DESINFECCION_AVANZADA:
                precios.put(TipoVehiculo.AUTOMOVIL, 60000.0);
                precios.put(TipoVehiculo.CAMIONETA, 75000.0);
                break;
            case COMBO_1:
                precios.put(TipoVehiculo.AUTOMOVIL, 80000.0);
                precios.put(TipoVehiculo.CAMIONETA, 95000.0);
                break;
            case COMBO_2:
                precios.put(TipoVehiculo.AUTOMOVIL, 120000.0);
                precios.put(TipoVehiculo.CAMIONETA, 140000.0);
                break;
            case COMBO_3:
                precios.put(TipoVehiculo.AUTOMOVIL, 150000.0);
                precios.put(TipoVehiculo.CAMIONETA, 180000.0);
                break;
        }
    }

    // Getters y Setters
    public TipoServicio getTipo() { return tipo; }
    public String getDescripcion() { return descripcion; }
    public double getPrecio(TipoVehiculo tipoVehiculo) {
        return precios.getOrDefault(tipoVehiculo, 0.0);
    }
}