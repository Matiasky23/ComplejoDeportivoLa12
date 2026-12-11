package com.example.complejodeportivola12.controlador;

import com.example.complejodeportivola12.excepciones.ValidacionReservaException;
import com.example.complejodeportivola12.modelo.*;
import com.example.complejodeportivola12.repository.ReservaRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.time.LocalDate;

public class FormularioController {

    @FXML private Label lblTituloFormulario;
    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtCorreo;
    @FXML private TextField txtCodigo;
    @FXML private ComboBox<String> cmbTipoCancha;
    @FXML private DatePicker dpFecha;
    @FXML private Spinner<Integer> spnHoras;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private CheckBox chkHorarioPrime;

    @FXML private VBox boxFutbolito;
    @FXML private ComboBox<String> cmbSuperficie;
    @FXML private CheckBox chkArbitro;

    @FXML private VBox boxBabyFutbol;
    @FXML private CheckBox chkTechada;
    @FXML private Spinner<Integer> spnPetos;

    @FXML private VBox boxFutbol11;
    @FXML private CheckBox chkIluminacion;
    @FXML private Spinner<Integer> spnBalones;

    private ReservaRepository repository;
    private PrincipalController principalController;
    private ReservaCancha reservaEnEdicion;

    @FXML
    public void initialize() {
        cmbTipoCancha.setItems(FXCollections.observableArrayList("Futbolito", "Baby Fútbol", "Fútbol 11"));
        cmbTipoCancha.setValue("Futbolito");

        cmbEstado.setItems(FXCollections.observableArrayList("Pendiente", "Confirmada", "Finalizada"));
        cmbEstado.setValue("Pendiente");

        cmbSuperficie.setItems(FXCollections.observableArrayList("Pasto Sintético", "Pasto Natural"));
        cmbSuperficie.setValue("Pasto Sintético");

        spnHoras.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 5, 1));
        spnPetos.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 20, 0));
        spnBalones.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 0));
        dpFecha.setValue(LocalDate.now());
    }

    public void inicializarDatos(ReservaRepository repo, PrincipalController principal, ReservaCancha editar) {
        this.repository = repo;
        this.principalController = principal;
        this.reservaEnEdicion = editar;

        if (editar != null) {
            lblTituloFormulario.setText("EDITAR RESERVA: " + editar.getCodigoReserva());
            txtCodigo.setText(editar.getCodigoReserva());
            txtCodigo.setDisable(true);
            cmbTipoCancha.setValue(editar.getTipoCancha());
            cmbTipoCancha.setDisable(true);
            dpFecha.setValue(editar.getFecha());
            spnHoras.getValueFactory().setValue(editar.getHorasArriendo());
            cmbEstado.setValue(editar.getEstado());
            chkHorarioPrime.setSelected(editar.isEsHorarioPrime());

            Cliente c = editar.getCliente();
            txtRut.setText(c.getRut());
            txtNombre.setText(c.getNombreCompleto());
            txtTelefono.setText(c.getTelefono());
            txtCorreo.setText(c.getCorreo());

            actualizarCamposEspecificos();
            if (editar instanceof CanchaFutbolito f) {
                cmbSuperficie.setValue(f.getTipoSuperficie());
                chkArbitro.setSelected(f.isIncluyeArbitro());
            } else if (editar instanceof CanchaBabyFutbol b) {
                chkTechada.setSelected(b.isEsTechada());
                spnPetos.getValueFactory().setValue(b.getCantidadPetos());
            } else if (editar instanceof CanchaFutbol11 f11) {
                chkIluminacion.setSelected(f11.isIluminacionTorres());
                spnBalones.getValueFactory().setValue(f11.getCantidadBalonesPro());
            }
        }
    }

    @FXML
    public void actualizarCamposEspecificos() {
        String tipo = cmbTipoCancha.getValue();
        boolean esFutbolito = "Futbolito".equals(tipo);
        boolean esBaby = "Baby Fútbol".equals(tipo);
        boolean esF11 = "Fútbol 11".equals(tipo);

        boxFutbolito.setVisible(esFutbolito);
        boxFutbolito.setManaged(esFutbolito);
        boxBabyFutbol.setVisible(esBaby);
        boxBabyFutbol.setManaged(esBaby);
        boxFutbol11.setVisible(esF11);
        boxFutbol11.setManaged(esF11);
    }

    @FXML
    public void buscarClientePorRut() {
        String rut = txtRut.getText().trim();
        if (rut.isEmpty()) return;
        try {
            Cliente c = repository.buscarCliente(rut);
            if (c != null) {
                txtNombre.setText(c.getNombreCompleto());
                txtTelefono.setText(c.getTelefono());
                txtCorreo.setText(c.getCorreo());
            } else {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Cliente nuevo", "RUT no registrado. Completa los datos para crearlo.");
            }
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    public void guardarReserva() {
        try {
            validarCampos();
            Cliente cliente = new Cliente(
                    txtRut.getText().trim(),
                    txtNombre.getText().trim(),
                    txtTelefono.getText().trim(),
                    txtCorreo.getText().trim()
            );

            String codigo = txtCodigo.getText().trim();
            LocalDate fecha = dpFecha.getValue();
            int horas = spnHoras.getValue();
            boolean prime = chkHorarioPrime.isSelected();
            String estado = cmbEstado.getValue();
            String tipo = cmbTipoCancha.getValue();

            ReservaCancha reserva = switch (tipo) {
                case "Futbolito" -> new CanchaFutbolito(codigo, fecha, horas, prime, estado, cliente,
                        cmbSuperficie.getValue(), chkArbitro.isSelected());
                case "Baby Fútbol" -> new CanchaBabyFutbol(codigo, fecha, horas, prime, estado, cliente,
                        chkTechada.isSelected(), spnPetos.getValue());
                default -> new CanchaFutbol11(codigo, fecha, horas, prime, estado, cliente,
                        chkIluminacion.isSelected(), spnBalones.getValue());
            };

            if (reservaEnEdicion == null) {
                if (repository.existeCodigo(codigo)) {
                    throw new ValidacionReservaException("El código de reserva '" + codigo + "' ya existe.");
                }
                int activasCliente = repository.contarActivasCliente(cliente.getRut());
                int activasTipo = repository.contarActivasTipo(tipo);
                if (!reserva.validarDisponibilidad(activasCliente, activasTipo)) {
                    throw new ValidacionReservaException("No hay cupo disponible o el cliente alcanzó el máximo de 3 reservas activas.");
                }
                repository.registrar(reserva);
            } else {
                repository.actualizar(reserva);
            }

            principalController.cargarDatos();
            cerrarVentana();
        } catch (ValidacionReservaException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", e.getMessage());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error BD", "No se pudo guardar: " + e.getMessage());
        }
    }

    private void validarCampos() throws ValidacionReservaException {
        if (txtRut.getText().trim().isEmpty() || txtNombre.getText().trim().isEmpty() || txtCodigo.getText().trim().isEmpty()) {
            throw new ValidacionReservaException("RUT, Nombre del cliente y Código de reserva son obligatorios.");
        }
        if (dpFecha.getValue() == null) {
            throw new ValidacionReservaException("Debes seleccionar una fecha válida.");
        }
    }

    @FXML
    public void cancelar() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtCodigo.getScene().getWindow();
        stage.close();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}