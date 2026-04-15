import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        // Configuración de la ventana
        setTitle("TESEPET - Sistema de Gestión");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 1, 10, 10));

        // Título principal
        JLabel titulo = new JLabel("TESEPET", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        // Botones
        JButton btnAgregar = new JButton("AGREGAR ANIMAL");
        JButton btnBuscar = new JButton("BUSCAR / GESTIONAR");

        // --- LÓGICA DE LOS BOTONES ---

        // Al picar "AGREGAR", abrimos la ventana del Carnet (Paso 2)
        btnAgregar.addActionListener(e -> {
            new CarnetForm().setVisible(true); 
        });

        // Al picar "BUSCAR", por ahora solo un aviso (Paso 3)
        btnBuscar.addActionListener(e -> {
    new BusquedaForm().setVisible(true); 
});

        // Agregar elementos a la ventana
        add(titulo);
        add(btnAgregar);
        add(btnBuscar);
    }

    public static void main(String[] args) {
        // 1. Intentamos conectar a la DB antes de abrir la interfaz
        System.out.println("Iniciando conexión...");
        Conexion.conectar(); 

        // 2. Ejecutamos la interfaz
        SwingUtilities.invokeLater(() -> {
            new MenuPrincipal().setVisible(true);
        });
    }
}