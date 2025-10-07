import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class DateRangePicker extends JDialog {
    private JSpinner spnDesde;
    private JSpinner spnHasta;
    private JButton btnAceptar;
    private JButton btnCancelar;
    private boolean accepted = false;

    public DateRangePicker(Frame parent) {
        super(parent, "Seleccionar Rango de Fechas", true);
        inicializarComponentes();
        pack();
        setLocationRelativeTo(parent);
    }

    private void inicializarComponentes() {
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Fecha Desde:"));
        spnDesde = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor editorDesde = new JSpinner.DateEditor(spnDesde, "dd/MM/yyyy");
        spnDesde.setEditor(editorDesde);
        add(spnDesde);

        add(new JLabel("Fecha Hasta:"));
        spnHasta = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor editorHasta = new JSpinner.DateEditor(spnHasta, "dd/MM/yyyy");
        spnHasta.setEditor(editorHasta);
        add(spnHasta);

        btnAceptar = new JButton("Aceptar");
        btnCancelar = new JButton("Cancelar");

        JPanel panelBotones = new JPanel(new FlowLayout());
        panelBotones.add(btnAceptar);
        panelBotones.add(btnCancelar);

        add(new JLabel());
        add(panelBotones);

        // Configurar acciones de los botones
        btnAceptar.addActionListener(e -> {
            accepted = true;
            setVisible(false);
        });

        btnCancelar.addActionListener(e -> {
            accepted = false;
            setVisible(false);
        });
    }

    public boolean isAccepted() {
        return accepted;
    }

    public Date getFechaDesde() {
        return (Date) spnDesde.getValue();
    }

    public Date getFechaHasta() {
        return (Date) spnHasta.getValue();
    }
}