package org.example.prueba;

import javafx.fxml.FXML;
import javafx.scene.control.*;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class HelloController {
    @FXML
    private Label welcomeText;
    @FXML
    private TextField txtNombres;
    @FXML
    private TextField txtApellidos;
    @FXML
    private TextField txtCorreo;
    @FXML
    private TextField txtTelefono;
    @FXML
    private RadioButton rdMasculino, rdFemenino, rdOtro;
    @FXML
    private ComboBox<String> cbNivelInstruccion;
    @FXML
    private CheckBox chAcepto;
    @FXML
    private ToggleGroup grupoGenero;
    @FXML
    public boolean validarFormulario(){
        if (txtNombres.getText().trim().isEmpty()) {
            mostrarAlerta("Validación", "El nombre es obligatorio.", Alert.AlertType.WARNING);
            txtNombres.requestFocus();
            return false;
        }
        if (txtApellidos.getText().trim().isEmpty()) {
            mostrarAlerta("Validación", "El apellido es obligatorio.", Alert.AlertType.WARNING);
            txtApellidos.requestFocus();
            return false;
        }

        if (txtCorreo.getText().trim().isEmpty()) {
            mostrarAlerta("Validación", "El correo es obligatorio.", Alert.AlertType.WARNING);
            txtCorreo.requestFocus();
            return false;
        }
        String nombre = txtNombres.getText().trim();
        if (nombre.length() < 3) {
            mostrarAlerta("Validación", "El nombre debe tener al menos 3 caracteres.", Alert.AlertType.WARNING);
            txtNombres.requestFocus();
            return false;
        }
        if (nombre.length() > 50) {
            mostrarAlerta("Validación", "El nombre no puede superar los 50 caracteres.", Alert.AlertType.WARNING);
            txtNombres.requestFocus();
            return false;
        }
        String correo = txtCorreo.getText().trim();
        if (correo.length() < 5 || !correo.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            mostrarAlerta("Validación", "El correo electrónico no tiene un formato válido.", Alert.AlertType.WARNING);
            txtCorreo.requestFocus();
            return false;
        }
        String telefono = txtTelefono.getText().trim();
        if (telefono.isEmpty()) {
            mostrarAlerta("Validación", "El teléfono es obligatorio.", Alert.AlertType.WARNING);
            txtTelefono.requestFocus();
            return false;
        }
        if (!telefono.matches("\\d+")) { // solo dígitos
            mostrarAlerta("Validación", "El teléfono solo debe contener números.", Alert.AlertType.WARNING);
            txtTelefono.requestFocus();
            return false;
        }
        if (telefono.length() != 10) { // ejemplo: exactamente 10 dígitos
            mostrarAlerta("Validación", "El teléfono debe tener 10 dígitos.", Alert.AlertType.WARNING);
            txtTelefono.requestFocus();
            return false;
        }
        if (grupoGenero.getSelectedToggle() == null) {
            mostrarAlerta("Validación", "Debe seleccionar un género.", Alert.AlertType.WARNING);
            return false;
        }
        if (cbNivelInstruccion.getValue() == null || cbNivelInstruccion.getValue().toString().isEmpty()) {
            mostrarAlerta("Validación", "Debe seleccionar el nivel de instrucción.", Alert.AlertType.WARNING);
            cbNivelInstruccion.requestFocus();
            return false;
        }
        return  true;
    }
    @FXML
    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
    @FXML
    private void guardarRegistro(){
        if (!validarFormulario()) {
            return;
        }
        Conexion conexion = new Conexion();
        conexion.conectar();
        String sql = "INSERT INTO hoja_vida (nombres, apellidos, correo, telefono, genero, nivel_instruccion) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conexion.getConexion().prepareStatement(sql)) {

            ps.setString(1, txtNombres.getText().trim());
            ps.setString(2, txtApellidos.getText().trim());
            ps.setString(3, txtCorreo.getText().trim());
            ps.setString(4, txtTelefono.getText().trim());
            ps.setString(5, ((RadioButton) grupoGenero.getSelectedToggle()).getText());
            ps.setString(6, cbNivelInstruccion.getValue());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                mostrarAlerta("Éxito", "Registro guardado correctamente.", Alert.AlertType.INFORMATION);
            }

        } catch (SQLException e) {
            // Manejo de excepciones: nunca dejar que la app se caiga
            mostrarAlerta("Error de base de datos",
                    "No se pudo guardar el registro:\n" + e.getMessage(),
                    Alert.AlertType.ERROR);
        } catch (Exception e) {
            mostrarAlerta("Error inesperado", e.getMessage(), Alert.AlertType.ERROR);
        }
    }


    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
