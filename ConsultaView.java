import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class ConsultaView extends JPanel {
    private JComboBox<TipoServicio> cmbTipoServicio;
    private JComboBox<Empleado> cmbEmpleado;
    private JButton btnConsultarServicio;
    private JButton btnConsultarEmpleado;
    private JButton btnConsultarRango;
    private JButton btnResumenServicios;
    private JButton btnResumenEmpleados;
    private JTable tablaResultados;
    private JTextArea txtResumen;

    public ConsultaView() {
        setLayout(new BorderLayout(10, 10));
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        // Panel de controles
        JPanel panelControles = new JPanel(new GridLayout(3, 3, 10, 10));
        panelControles.setBorder(BorderFactory.createTitledBorder("Filtros de Consulta"));

        panelControles.add(new JLabel("Por Tipo de Servicio:"));
        cmbTipoServicio = new JComboBox<>(TipoServicio.values());
        panelControles.add(cmbTipoServicio);
        btnConsultarServicio = new JButton("Consultar");
        panelControles.add(btnConsultarServicio);

        panelControles.add(new JLabel("Por Empleado:"));
        cmbEmpleado = new JComboBox<>();
        panelControles.add(cmbEmpleado);
        btnConsultarEmpleado = new JButton("Consultar");
        panelControles.add(btnConsultarEmpleado);

        panelControles.add(new JLabel("Por Rango de Fechas:"));
        panelControles.add(new JLabel()); // Espacio vacío
        btnConsultarRango = new JButton("Seleccionar Rango");
        panelControles.add(btnConsultarRango);

        // Panel de resumen
        JPanel panelResumen = new JPanel(new GridLayout(1, 2, 10, 10));
        btnResumenServicios = new JButton("Resumen por Servicios");
        btnResumenEmpleados = new JButton("Resumen por Empleados");
        panelResumen.add(btnResumenServicios);
        panelResumen.add(btnResumenEmpleados);

        // Tabla de resultados
        tablaResultados = new JTable();
        JScrollPane scrollTabla = new JScrollPane(tablaResultados);
        scrollTabla.setBorder(BorderFactory.createTitledBorder("Resultados de la Consulta"));

        // Área de resumen
        txtResumen = new JTextArea(5, 50);
        txtResumen.setEditable(false);
        JScrollPane scrollResumen = new JScrollPane(txtResumen);
        scrollResumen.setBorder(BorderFactory.createTitledBorder("Resumen Financiero"));

        // Organizar componentes
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.add(panelControles, BorderLayout.NORTH);
        panelSuperior.add(panelResumen, BorderLayout.SOUTH);

        add(panelSuperior, BorderLayout.NORTH);
        add(scrollTabla, BorderLayout.CENTER);
        add(scrollResumen, BorderLayout.SOUTH);
    }

    // Getters para el controlador
    public JComboBox<TipoServicio> getCmbTipoServicio() { return cmbTipoServicio; }
    public JComboBox<Empleado> getCmbEmpleado() { return cmbEmpleado; }
    public JButton getBtnConsultarServicio() { return btnConsultarServicio; }
    public JButton getBtnConsultarEmpleado() { return btnConsultarEmpleado; }
    public JButton getBtnConsultarRango() { return btnConsultarRango; }
    public JButton getBtnResumenServicios() { return btnResumenServicios; }
    public JButton getBtnResumenEmpleados() { return btnResumenEmpleados; }
    public JTable getTablaResultados() { return tablaResultados; }
    public JTextArea getTxtResumen() { return txtResumen; }
}