import javax.swing.*;
import java.awt.*;

public class MainView extends JFrame {
    private JTabbedPane tabbedPane;
    private RegistroView registroView;
    private ConsultaView consultaView;

    public MainView() {
        setTitle("Centro de Lavado La Estrella - Sistema de Producción");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        inicializarComponentes();
    }

    private void inicializarComponentes() {
        tabbedPane = new JTabbedPane();

        registroView = new RegistroView();
        consultaView = new ConsultaView();

        tabbedPane.addTab("Registro de Producción", registroView);
        tabbedPane.addTab("Consultas y Reportes", consultaView);

        add(tabbedPane, BorderLayout.CENTER);
    }

    public RegistroView getRegistroView() { return registroView; }
    public ConsultaView getConsultaView() { return consultaView; }
}