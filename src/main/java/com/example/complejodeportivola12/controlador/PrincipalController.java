package com.example.complejodeportivola12.controlador;

import com.example.complejodeportivola12.dao.ReservaDAOImpl;
import com.example.complejodeportivola12.modelo.ReservaCancha;
import com.example.complejodeportivola12.repository.ReservaRepository;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PrincipalController {

    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cmbFiltroTipo;
    @FXML private ComboBox<String> cmbFiltroEstado;
    @FXML private TableView<ReservaCancha> tablaReservas;
    @FXML private TableColumn<ReservaCancha, String> colCodigo;
    @FXML private TableColumn<ReservaCancha, String> colTipo;
    @FXML private TableColumn<ReservaCancha, String> colFecha;
    @FXML private TableColumn<ReservaCancha, Number> colHoras;
    @FXML private TableColumn<ReservaCancha, String> colCliente;
    @FXML private TableColumn<ReservaCancha, String> colRut;
    @FXML private TableColumn<ReservaCancha, String> colEstado;
    @FXML private TableColumn<ReservaCancha, Number> colTotal;
    @FXML private Label lblResumen;

    private final ReservaRepository repository = new ReservaRepository(new ReservaDAOImpl());
    private final ObservableList<ReservaCancha> listaObservable = FXCollections.observableArrayList();
    private List<ReservaCancha> todasLasReservas;

    @FXML
    public void initialize() {
        cmbFiltroTipo.setItems(FXCollections.observableArrayList("Todos", "Futbolito", "Baby Fútbol", "Fútbol 11"));
        cmbFiltroTipo.setValue("Todos");

        cmbFiltroEstado.setItems(FXCollections.observableArrayList("Todos", "Pendiente", "Confirmada", "Finalizada"));
        cmbFiltroEstado.setValue("Todos");

        colCodigo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCodigoReserva()));
        colTipo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTipoCancha()));
        colFecha.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getFecha().toString()));
        colHoras.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getHorasArriendo()));
        colCliente.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCliente().getNombreCompleto()));
        colRut.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCliente().getRut()));
        colEstado.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEstado()));
        colTotal.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().calcularCostoTotal()));

        tablaReservas.setItems(listaObservable);
        cargarDatos();
    }

    public void cargarDatos() {
        try {
            todasLasReservas = repository.obtenerTodas();
            actualizarTabla(todasLasReservas);
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", "No se pudieron cargar las reservas: " + e.getMessage());
        }
    }

    private void actualizarTabla(List<ReservaCancha> datos) {
        listaObservable.setAll(datos);
        double ingresos = datos.stream().mapToDouble(ReservaCancha::calcularCostoTotal).sum();
        lblResumen.setText(String.format("Total reservas: %d | Ingresos: $%,.0f", datos.size(), ingresos));
    }

    @FXML
    public void filtrarReservas() {
        if (todasLasReservas == null) return;
        String texto = txtBuscar.getText() == null ? "" : txtBuscar.getText().trim();
        String tipo = cmbFiltroTipo.getValue();
        String estado = cmbFiltroEstado.getValue();

        List<ReservaCancha> filtradas = todasLasReservas.stream()
                .filter(r -> texto.isEmpty() || r.getCliente().coincideBusqueda(texto))
                .filter(r -> "Todos".equals(tipo) || r.getTipoCancha().equals(tipo))
                .filter(r -> "Todos".equals(estado) || r.getEstado().equals(estado))
                .collect(Collectors.toList());

        actualizarTabla(filtradas);
    }

    @FXML
    public void limpiarFiltros() {
        txtBuscar.clear();
        cmbFiltroTipo.setValue("Todos");
        cmbFiltroEstado.setValue("Todos");
        if (todasLasReservas != null) actualizarTabla(todasLasReservas);
    }

    @FXML
    public void abrirNuevaReserva() {
        abrirModalFormulario(null);
    }

    @FXML
    public void abrirEditarReserva() {
        ReservaCancha seleccionada = tablaReservas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Selecciona una reserva de la tabla para editar.");
            return;
        }
        abrirModalFormulario(seleccionada);
    }

    private void abrirModalFormulario(ReservaCancha reservaEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista-formulario.fxml"));
            Scene scene = new Scene(loader.load());
            FormularioController controller = loader.getController();
            controller.inicializarDatos(repository, this, reservaEditar);

            Stage stage = new Stage();
            stage.setTitle(reservaEditar == null ? "Nueva Reserva" : "Editar Reserva");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            stage.showAndWait();
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir el formulario: " + e.getMessage());
        }
    }

    @FXML
    public void eliminarReserva() {
        ReservaCancha seleccionada = tablaReservas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Selecciona una reserva para eliminar.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "¿Eliminar la reserva " + seleccionada.getCodigoReserva() + "?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> res = confirm.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.YES) {
            try {
                repository.eliminar(seleccionada.getCodigoReserva());
                cargarDatos();
            } catch (SQLException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo eliminar: " + e.getMessage());
            }
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}