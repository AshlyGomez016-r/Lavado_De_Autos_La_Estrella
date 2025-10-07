import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.*;

public class ConsultaController {
    private ConsultaView view;
    private CentroLavadoModel model;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public ConsultaController(ConsultaView view, CentroLavadoModel model) {
        this.view = view;
        this.model = model;
        configurarEventos();
        cargarDatos();
    }

    private void configurarEventos() {
        view.getBtnConsultarServicio().addActionListener(e -> consultarPorTipoServicio());
        view.getBtnConsultarEmpleado().addActionListener(e -> consultarPorEmpleado());
        view.getBtnConsultarRango().addActionListener(e -> consultarPorRangoFechas());
        view.getBtnResumenServicios().addActionListener(e -> mostrarResumenServicios());
        view.getBtnResumenEmpleados().addActionListener(e -> mostrarResumenEmpleados());
    }

    private void cargarDatos() {
        // Cargar empleados en el combo box
        DefaultComboBoxModel<Empleado> modeloEmpleados = new DefaultComboBoxModel<>();
        for (Empleado empleado : model.getEmpleados()) {
            modeloEmpleados.addElement(empleado);
        }
        view.getCmbEmpleado().setModel(modeloEmpleados);
    }

    private void consultarPorTipoServicio() {
        TipoServicio tipoServicio = (TipoServicio) view.getCmbTipoServicio().getSelectedItem();
        if (tipoServicio == null) return;

        List<RegistroProduccion> registros = model.getProduccionPorTipoServicio(tipoServicio);
        mostrarRegistrosEnTabla(registros, "Producción por Tipo de Servicio: " + tipoServicio.getDescripcion());
    }

    private void consultarPorEmpleado() {
        Empleado empleado = (Empleado) view.getCmbEmpleado().getSelectedItem();
        if (empleado == null) return;

        List<RegistroProduccion> registros = model.getProduccionPorEmpleado(empleado);
        mostrarRegistrosEnTabla(registros, "Producción por Empleado: " + empleado.getNombre());
    }

    private void consultarPorRangoFechas() {
        DateRangePicker picker = new DateRangePicker((JFrame) SwingUtilities.getWindowAncestor(view));
        picker.setVisible(true);

        if (picker.isAccepted()) {
            Date desde = picker.getFechaDesde();
            Date hasta = picker.getFechaHasta();

            List<RegistroProduccion> registros = model.getProduccionPorRangoFechas(desde, hasta);
            mostrarRegistrosEnTabla(registros,
                    String.format("Producción del %s al %s", sdf.format(desde), sdf.format(hasta)));
        }
    }

    private void mostrarResumenServicios() {
        Map<TipoServicio, Double> resumen = model.getResumenPorTipoServicio();
        mostrarResumenEnTexto(resumen, "Resumen por Tipo de Servicio");
    }

    private void mostrarResumenEmpleados() {
        Map<Empleado, Double> resumen = model.getResumenPorEmpleado();
        mostrarResumenEnTexto(resumen, "Resumen por Empleado");
    }

    private void mostrarRegistrosEnTabla(List<RegistroProduccion> registros, String titulo) {
        String[] columnNames = {"Fecha", "Empleado", "Servicio", "Tipo Vehículo", "Placa", "Valor"};
        List<Object[]> data = new ArrayList<>();

        for (RegistroProduccion registro : registros) {
            Object[] row = {
                    sdf.format(registro.getFecha()),
                    registro.getEmpleado().getNombre(),
                    registro.getServicio().getTipo().getDescripcion(),
                    registro.getTipoVehiculo().getDescripcion(),
                    registro.getPlacaVehiculo(),
                    String.format("$%,.0f", registro.getValor())
            };
            data.add(row);
        }

        CustomTableModel modeloTabla = new CustomTableModel(columnNames, data);
        view.getTablaResultados().setModel(modeloTabla);
        view.getTxtResumen().setText(titulo + " - Total registros: " + registros.size());
    }

    private <T> void mostrarResumenEnTexto(Map<T, Double> resumen, String titulo) {
        StringBuilder sb = new StringBuilder();
        sb.append(titulo).append("\n");
        sb.append("=").append(titulo.length()).append("=\n\n");

        double total = 0;
        for (Map.Entry<T, Double> entry : resumen.entrySet()) {
            sb.append(String.format("%-30s $%,12.0f\n", entry.getKey().toString(), entry.getValue()));
            total += entry.getValue();
        }

        sb.append("\n").append(String.format("%-30s $%,12.0f", "TOTAL GENERAL:", total));
        view.getTxtResumen().setText(sb.toString());
        view.getTablaResultados().setModel(new javax.swing.table.DefaultTableModel());
    }
}