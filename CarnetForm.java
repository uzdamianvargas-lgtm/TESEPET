import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class CarnetForm extends JFrame {
    private JTextField txtNombre, txtRaza, txtEdad, txtColor, txtTutor, txtCelular;
    private JComboBox<String> comboEspecie; // Cambiado de JTextField a JComboBox
    private JRadioButton rbMacho, rbHembra;
    private ButtonGroup grupoSexo;

    public CarnetForm() {
        setTitle("Carnet de Vacunación Animal - TESEPET");
        setSize(500, 650);
        setLayout(new GridLayout(11, 2, 10, 10));
        setLocationRelativeTo(null);

        // --- CAMPOS DEL TUTOR ---
        add(new JLabel(" Nombre del Tutor:"));
        txtTutor = new JTextField(); add(txtTutor);
        add(new JLabel(" Celular:"));
        txtCelular = new JTextField(); add(txtCelular);

        // --- CAMPOS DEL ANIMAL ---
        add(new JLabel(" Nombre del Animal:"));
        txtNombre = new JTextField(); add(txtNombre);
        add(new JLabel(" Raza:"));
        txtRaza = new JTextField(); add(txtRaza);
        add(new JLabel(" Edad:"));
        txtEdad = new JTextField(); add(txtEdad);

        add(new JLabel(" Sexo:"));
        JPanel panelSexo = new JPanel();
        rbMacho = new JRadioButton("Macho");
        rbHembra = new JRadioButton("Hembra");
        grupoSexo = new ButtonGroup();
        grupoSexo.add(rbMacho); grupoSexo.add(rbHembra);
        panelSexo.add(rbMacho); panelSexo.add(rbHembra);
        add(panelSexo);

        // --- SELECCIÓN DE ESPECIE ---
        add(new JLabel(" Especie (Nombre Científico):"));
        String[] especies = { "Canis lupus familiaris (Perro)", "Felis catus (Gato)" };
        comboEspecie = new JComboBox<>(especies);
        add(comboEspecie);

        // --- CAMPO COLOR CON BOTÓN AGREGAR ---
        add(new JLabel(" Color principal:"));
        txtColor = new JTextField(); add(txtColor);
        
        add(new JLabel(" ¿Más colores?"));
        JButton btnMasColor = new JButton("Agregar otro color");
        add(btnMasColor);

        // --- BOTONES DE ACCIÓN ---
        JButton btnAlta = new JButton("ALTA (Guardar)");
        JButton btnImprimir = new JButton("IMPRIMIR CARNET");
        add(btnAlta);
        add(btnImprimir);

        // --- LÓGICA DE BOTONES ---

        btnMasColor.addActionListener(e -> {
            String colorExtra = JOptionPane.showInputDialog(this, "Ingresa el color adicional:");
            if (colorExtra != null && !colorExtra.isEmpty()) {
                String actual = txtColor.getText();
                txtColor.setText(actual.isEmpty() ? colorExtra : actual + ", " + colorExtra);
            }
        });

        btnAlta.addActionListener(e -> guardarDatos());
        btnImprimir.addActionListener(e -> imprimirFicha());
    }

    private void guardarDatos() {
    String sql = "INSERT INTO mascotas (nombre_tutor, celular_tutor, nombre_animal, raza, edad, sexo, especie, color) VALUES (?,?,?,?,?,?,?,?)";
    
    // Agregamos Statement.RETURN_GENERATED_KEYS para que MySQL nos devuelva el ID
    try (Connection con = Conexion.conectar();
         PreparedStatement ps = con.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {
        
        ps.setString(1, txtTutor.getText());
        ps.setString(2, txtCelular.getText());
        ps.setString(3, txtNombre.getText());
        ps.setString(4, txtRaza.getText());
        ps.setString(5, txtEdad.getText());
        ps.setString(6, rbMacho.isSelected() ? "Macho" : "Hembra");
        ps.setString(7, comboEspecie.getSelectedItem().toString());
        ps.setString(8, txtColor.getText());

        ps.executeUpdate();

        // --- AQUÍ OBTENEMOS EL ID GENERADO ---
        java.sql.ResultSet rs = ps.getGeneratedKeys();
        int idGenerado = 0;
        if (rs.next()) {
            idGenerado = rs.getInt(1); // Este es el ID que puso MySQL
        }

        // Mostramos el ID en el mensaje para que el usuario lo anote
        JOptionPane.showMessageDialog(this, 
            "¡Animal registrado con éxito!\nID ASIGNADO: " + idGenerado, 
            "Registro Exitoso", 
            JOptionPane.INFORMATION_MESSAGE);
            
        limpiarCampos();
        
        } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage());
        }
    }

    private void imprimirFicha() {
        try {
            String nombreArchivo = "Carnet_" + txtNombre.getText() + ".txt";
            FileWriter writer = new FileWriter(nombreArchivo);
            
            writer.write("==========================================\n");
            writer.write("          TESEPET - CARNET ANIMAL         \n");
            writer.write("==========================================\n\n");
            writer.write(" DATOS DEL TUTOR:\n");
            writer.write(" Nombre: " + txtTutor.getText() + "\n");
            writer.write(" Celular: " + txtCelular.getText() + "\n\n");
            writer.write(" DATOS DE LA MASCOTA:\n");
            writer.write(" Nombre: " + txtNombre.getText() + "\n");
            writer.write(" Especie: " + comboEspecie.getSelectedItem().toString() + "\n");
            writer.write(" Raza: " + txtRaza.getText() + "\n");
            writer.write(" Edad: " + txtEdad.getText() + "\n");
            writer.write(" Sexo: " + (rbMacho.isSelected() ? "Macho" : "Hembra") + "\n");
            writer.write(" Color: " + txtColor.getText() + "\n\n");
            writer.write("==========================================\n");
            writer.write("        ¡Gracias por confiar en TESE!      \n");
            writer.close();

            File file = new File(nombreArchivo);
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(file);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al generar impresión: " + ex.getMessage());
        }
    }

    private void limpiarCampos() {
        txtTutor.setText(""); txtCelular.setText(""); txtNombre.setText("");
        txtRaza.setText(""); txtEdad.setText(""); 
        txtColor.setText(""); grupoSexo.clearSelection();
        comboEspecie.setSelectedIndex(0); // Reinicia el combo a la primera opción
    }
}