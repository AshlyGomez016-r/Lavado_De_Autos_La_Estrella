import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class RegistroView extends JPanel {
    private JComboBox<Empleado> cmbEmpleado;
    private JComboBox<Servicio> cmbServicio;
    private JComboBox<TipoVehiculo> cmbTipoVehiculo;
    private JTextField txtPlaca;
    private JButton btnRegistrar;
    private JTextArea txtLog;

    public RegistroView() {
        setLayout(new BorderLayout(10, 10));
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        // Panel de entrada de datos
        JPanel panelEntrada = new JPanel(new GridLayout(5, 2, 10, 10));
        panelEntrada.setBorder(BorderFactory.createTitledBorder("Nuevo Registro de Servicio"));

        panelEntrada.add(new JLabel("Empleado:"));
        cmbEmpleado = new JComboBox<>();
        panelEntrada.add(cmbEmpleado);

        panelEntrada.add(new JLabel("Servicio:"));
        cmbServicio = new JComboBox<>();
        panelEntrada.add(cmbServicio);

        panelEntrada.add(new JLabel("Tipo de Vehículo:"));
        cmbTipoVehiculo = new JComboBox<>(TipoVehiculo.values());
        panelEntrada.add(cmbTipoVehiculo);

        panelEntrada.add(new JLabel("Placa del Vehículo:"));
        txtPlaca = new JTextField();
        panelEntrada.add(txtPlaca);

        panelEntrada.add(new JLabel());
        btnRegistrar = new JButton("Registrar Servicio");
        panelEntrada.add(btnRegistrar);

        // Área de log
        txtLog = new JTextArea(10, 50);
        txtLog.setEditable(false);
        JScrollPane scrollLog = new JScrollPane(txtLog);
        scrollLog.setBorder(BorderFactory.createTitledBorder("Registro de Actividades"));

        // Organizar componentes
        add(panelEntrada, BorderLayout.NORTH);
        add(scrollLog, BorderLayout.CENTER);
    }

    // Getters para el controlador
    public JComboBox<Empleado> getCmbEmpleado() { return cmbEmpleado; }
    public JComboBox<Servicio> getCmbServicio() { return cmbServicio; }
    public JComboBox<TipoVehiculo> getCmbTipoVehiculo() { return cmbTipoVehiculo; }
    public JTextField getTxtPlaca() { return txtPlaca; }
    public JButton getBtnRegistrar() { return btnRegistrar; }
    public JTextArea getTxtLog() { return txtLog; }
}