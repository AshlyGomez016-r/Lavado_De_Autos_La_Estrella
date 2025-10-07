import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

public class RegistroController {
    private RegistroView view;
    private CentroLavadoModel model;

    public RegistroController(RegistroView view, CentroLavadoModel model) {
        this.view = view;
        this.model = model;
        configurarEventos();
        cargarDatos();
    }

    private void configurarEventos() {
        view.getBtnRegistrar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarServicio();
            }
        });
    }

    private void cargarDatos() {
        // Cargar empleados en el combo box
        DefaultComboBoxModel<Empleado> modeloEmpleados = new DefaultComboBoxModel<>();
        for (Empleado empleado : model.getEmpleados()) {
            modeloEmpleados.addElement(empleado);
        }
        view.getCmbEmpleado().setModel(modeloEmpleados);

        // Cargar servicios en el combo box
        DefaultComboBoxModel<Servicio> modeloServicios = new DefaultComboBoxModel<>();
        for (Servicio servicio : model.getServicios()) {
            modeloServicios.addElement(servicio);
        }
        view.getCmbServicio().setModel(modeloServicios);
    }

    private void registrarServicio() {
        try {
            Empleado empleado = (Empleado) view.getCmbEmpleado().getSelectedItem();
            Servicio servicio = (Servicio) view.getCmbServicio().getSelectedItem();
            TipoVehiculo tipoVehiculo = (TipoVehiculo) view.getCmbTipoVehiculo().getSelectedItem();
            String placa = view.getTxtPlaca().getText().trim();

            // Validaciones
            if (empleado == null || servicio == null || tipoVehiculo == null) {
                JOptionPane.showMessageDialog(view, "Por favor complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (placa.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Por favor ingrese la placa del vehículo", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Crear y agregar registro
            RegistroProduccion registro = new RegistroProduccion(0, new Date(), empleado, servicio, tipoVehiculo, placa);
            model.agregarRegistro(registro);

            // Mostrar en el log
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            String logEntry = String.format("[%s] %s - %s - %s - $%,.0f\n",
                    sdf.format(registro.getFecha()),
                    empleado.getNombre(),
                    servicio.getTipo().getDescripcion(),
                    tipoVehiculo.getDescripcion(),
                    registro.getValor());

            view.getTxtLog().append(logEntry);

            // Limpiar campos
            view.getTxtPlaca().setText("");

            JOptionPane.showMessageDialog(view, "Servicio registrado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error al registrar el servicio: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}