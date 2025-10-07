public class MainController {
    private MainView view;
    private CentroLavadoModel model;
    private RegistroController registroController;
    private ConsultaController consultaController;

    public MainController() {
        this.model = new CentroLavadoModel();
        this.view = new MainView();

        // Inicializar controladores específicos
        this.registroController = new RegistroController(view.getRegistroView(), model);
        this.consultaController = new ConsultaController(view.getConsultaView(), model);

        mostrarVista();
    }

    private void mostrarVista() {
        view.setVisible(true);
    }

    public static void main(String[] args) {
        // Ejecutar en el Event Dispatch Thread
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MainController();
            }
        });
    }
}