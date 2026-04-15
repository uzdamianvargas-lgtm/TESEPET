import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class BusquedaForm extends JFrame {
    private JTextField txtBusquedaID, txtNombre, txtRaza, txtEdad, txtEspecie, txtColor, txtTutor, txtCelular;
    private JButton btnBuscar, btnActualizar, btnBaja;
    private int idSeleccionado = -1;

    public BusquedaForm() {
        setTitle("Gestión de Pacientes - TESEPET");
        setSize(500, 700);
        // Usamos un diseño de rejilla para que quepan todos los datos que pediste
        setLayout(new GridLayout(12, 2, 10, 10));
        setLocationRelativeTo(null);

        // --- SECCIÓN DE BÚSQUEDA ---
        add(new JLabel(" Ingresa el ID del animal:"));
        txtBusquedaID = new JTextField(); add(txtBusquedaID);
        btnBuscar = new JButton("BUSCAR POR ID"); add(btnBuscar);
        add(new JLabel(" (El ID aparece al dar de alta)"));

        // --- CAMPOS PARA MOSTRAR / EDITAR ---
        add(new JLabel(" Nombre Mascota:"));
        txtNombre = new JTextField(); add(txtNombre);
        
        add(new JLabel(" Especie:"));
        txtEspecie = new JTextField(); add(txtEspecie);

        add(new JLabel(" Raza:"));
        txtRaza = new JTextField(); add(txtRaza);

        add(new JLabel(" Edad:"));
        txtEdad = new JTextField(); add(txtEdad);

        add(new JLabel(" Color:"));
        txtColor = new JTextField(); add(txtColor);

        add(new JLabel(" Nombre Tutor:"));
        txtTutor = new JTextField(); add(txtTutor);

        add(new JLabel(" Celular Tutor:"));
        txtCelular = new JTextField(); add(txtCelular);

        // --- BOTONES DE ACCIÓN ---
        btnActualizar = new JButton("GUARDAR CAMBIOS");
        btnBaja = new JButton("ELIMINAR REGISTRO");
        add(btnActualizar);
        add(btnBaja);

        // --- LÓGICA ---
        btnBuscar.addActionListener(e -> buscarPorID());
        btnActualizar.addActionListener(e -> actualizar());
        btnBaja.addActionListener(e -> eliminar());
    }

    private void buscarPorID() {
        String sql = "SELECT * FROM mascotas WHERE id = ?";
        try (Connection con = Conexion.conectar(); 
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, Integer.parseInt(txtBusquedaID.getText()));
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                idSeleccionado = rs.getInt("id");
                txtNombre.setText(rs.getString("nombre_animal"));
                txtEspecie.setText(rs.getString("especie"));
                txtRaza.setText(rs.getString("raza"));
                txtEdad.setText(rs.getString("edad"));
                txtColor.setText(rs.getString("color"));
                txtTutor.setText(rs.getString("nombre_tutor"));
                txtCelular.setText(rs.getString("celular_tutor"));
                JOptionPane.showMessageDialog(this, "Paciente encontrado.");
            } else {
                JOptionPane.showMessageDialog(this, "ID no encontrado en la base de datos.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Por favor, ingresa un número válido.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void actualizar() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Primero busca un paciente.");
            return;
        }

        String sql = "UPDATE mascotas SET nombre_animal=?, especie=?, raza=?, edad=?, color=?, nombre_tutor=?, celular_tutor=? WHERE id=?";
        try (Connection con = Conexion.conectar(); 
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, txtNombre.getText());
            ps.setString(2, txtEspecie.getText());
            ps.setString(3, txtRaza.getText());
            ps.setString(4, txtEdad.getText());
            ps.setString(5, txtColor.getText());
            ps.setString(6, txtTutor.getText());
            ps.setString(7, txtCelular.getText());
            ps.setInt(8, idSeleccionado);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "¡Datos de TESEPET actualizados correctamente!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + e.getMessage());
        }
    }

    private void eliminar() {
        if (idSeleccionado == -1) return;
        
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Estás seguro de eliminar este registro?", "Confirmar Baja", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            String sql = "DELETE FROM mascotas WHERE id = ?";
            try (Connection con = Conexion.conectar(); 
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, idSeleccionado);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Registro eliminado exitosamente.");
                limpiarCampos();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void limpiarCampos() {
        txtNombre.setText(""); txtEspecie.setText(""); txtRaza.setText("");
        txtEdad.setText(""); txtColor.setText(""); txtTutor.setText("");
        txtCelular.setText(""); txtBusquedaID.setText("");
        idSeleccionado = -1;
    }
}