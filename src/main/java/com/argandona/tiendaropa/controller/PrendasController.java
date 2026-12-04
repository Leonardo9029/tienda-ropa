package com.argandona.tiendaropa.controller;

import com.argandona.tiendaropa.dao.PrendasDaoException;
import com.argandona.tiendaropa.model.Pantalon;
import com.argandona.tiendaropa.model.Polera;
import com.argandona.tiendaropa.model.Prenda;
import com.argandona.tiendaropa.repository.IPrendasRepository;
import com.argandona.tiendaropa.repository.PrendasRepositoryImpl;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;
import java.util.Optional;

public class PrendasController {
    private Prenda prendaSeleccionada = null;
    private final IPrendasRepository repo;

    public PrendasController() {
        this.repo = new PrendasRepositoryImpl();
    }

    // Controles del Formulario
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtStock;
    @FXML private TextField txtPrecio;
    @FXML private CheckBox chkTemporada;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private Label lblOpcion;
    @FXML private ComboBox<String> cmbOpcion;
    @FXML private CheckBox chkEspecial;
    @FXML private TextField txtBuscarId;
    @FXML private Label lblModo;
    @FXML private Button btnGuardar;
    @FXML private Button btnActualizar;
    @FXML
    private Button btnEliminar;

    // Controles de la Tabla
    @FXML private TableView<Prenda> tablePrendas;
    @FXML private TableColumn<Prenda, Long> colId;
    @FXML private TableColumn<Prenda, String> colDescripcion;
    @FXML private TableColumn<Prenda, String> colTipo;
    @FXML private TableColumn<Prenda, Integer> colStock;
    @FXML private TableColumn<Prenda, Double> colPrecio;
    @FXML private TableColumn<Prenda, String> colTemporada;
    @FXML private TableColumn<Prenda, String> colPrecioFinal;

    @FXML
    public void initialize() {
        configurarFormulario();
        configurarColumnas();
        cargarTabla();

        // Escucha selección de fila en la tabla
        tablePrendas.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null) {
                cargarPrendaEnFormulario(seleccionado);
            }
        });
    }

    private void configurarFormulario() {
        cmbTipo.setItems(FXCollections.observableArrayList("Polera", "Pantalón"));

        // Según el tipo, cambian el texto del CheckBox y las opciones del segundo ComboBox
        cmbTipo.valueProperty().addListener((obs, anterior, actual) -> {
            if ("Polera".equals(actual)) {
                chkEspecial.setText("¿Es manga larga?");
                chkEspecial.setDisable(false);
                lblOpcion.setText("Talla:");
                cmbOpcion.setItems(FXCollections.observableArrayList(Polera.TALLAS));
                cmbOpcion.setValue(null);
                cmbOpcion.setDisable(false);
            } else if ("Pantalón".equals(actual)) {
                chkEspecial.setText("¿Tiene bolsillos?");
                chkEspecial.setDisable(false);
                lblOpcion.setText("Corte:");
                cmbOpcion.setItems(FXCollections.observableArrayList(Pantalon.CORTES));
                cmbOpcion.setValue(null);
                cmbOpcion.setDisable(false);
            } else {
                chkEspecial.setText("Atributo especial");
                chkEspecial.setDisable(true);
                lblOpcion.setText("Opción:");
                cmbOpcion.setItems(FXCollections.observableArrayList());
                cmbOpcion.setValue(null);
                cmbOpcion.setDisable(true);
            }
        });
        cmbTipo.getSelectionModel().selectFirst();
    }

    private void configurarColumnas() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

        colTipo.setCellValueFactory(cellData -> {
            Prenda p = cellData.getValue();
            if (p instanceof Polera) {
                Polera polera = (Polera) p;
                return new SimpleStringProperty("Polera (" + polera.getTalla() + ", "
                        + (polera.isEsMangaLarga() ? "Manga larga" : "Manga corta") + ")");
            } else if (p instanceof Pantalon) {
                Pantalon pantalon = (Pantalon) p;
                return new SimpleStringProperty("Pantalón (" + pantalon.getCorte() + ", "
                        + (pantalon.isTieneBolsillos() ? "Con bolsillos" : "Sin bolsillos") + ")");
            }
            return new SimpleStringProperty("Otro");
        });

        colTemporada.setCellValueFactory(cellData -> {
            boolean esDeTemporada = cellData.getValue().isEsDeTemporada();
            return new SimpleStringProperty(esDeTemporada ? "Sí" : "No");
        });

        // Campo calculado (no se persiste): si NO es de temporada, 20% de descuento
        colPrecioFinal.setCellValueFactory(cellData -> {
            Prenda p = cellData.getValue();
            double precioFinal = p.isEsDeTemporada() ? p.getPrecio() : p.getPrecio() * 0.8;
            return new SimpleStringProperty(String.format("%.2f", precioFinal));
        });
    }

    private void cargarPrendaEnFormulario(Prenda prenda) {
        this.prendaSeleccionada = prenda;
        txtDescripcion.setText(prenda.getDescripcion());
        txtStock.setText(String.valueOf(prenda.getStock()));
        txtPrecio.setText(String.valueOf(prenda.getPrecio()));
        chkTemporada.setSelected(prenda.isEsDeTemporada());

        if (prenda instanceof Polera) {
            Polera polera = (Polera) prenda;
            cmbTipo.setValue("Polera");
            chkEspecial.setSelected(polera.isEsMangaLarga());
            cmbOpcion.setValue(polera.getTalla());
        } else if (prenda instanceof Pantalon) {
            Pantalon pantalon = (Pantalon) prenda;
            cmbTipo.setValue("Pantalón");
            chkEspecial.setSelected(pantalon.isTieneBolsillos());
            cmbOpcion.setValue(pantalon.getCorte());
        }

        cmbTipo.setDisable(true);
        lblModo.setText("Modo: Editando ID #" + prenda.getId());
        btnGuardar.setDisable(true);
        btnActualizar.setDisable(false);
        btnEliminar.setDisable(false);
    }

    // Crear una prenda nueva
    @FXML
    public void guardarPrenda() {
        String resultadoReglasDeNegocio = this.reglasDeNegocio();
        // Si no es un texto vacio, entonces no se cumplio alguna regla de negocio y el flujo se corta
        if (!resultadoReglasDeNegocio.equals("")) {
            mostrarAlerta("Error", resultadoReglasDeNegocio);
            return;
        }
        try {
            Prenda prendaGuardar = construirPrendaDesdeFormulario(0);
            repo.crearPrenda(prendaGuardar);

            limpiarFormulario();
            cargarTabla();

        } catch (NumberFormatException e) {
            mostrarAlerta("Dato inválido", "El stock debe ser un número entero y el precio un número decimal (ej: 9000.0).");
        } catch (IllegalArgumentException e) {
            mostrarAlerta("Dato inválido", e.getMessage());
        } catch (PrendasDaoException e) {
            mostrarAlerta("Error de base de datos", e.getMessage());
        }
    }

    // Actualizar la prenda seleccionada (pide confirmar antes de persistir)
    @FXML
    public void actualizarPrenda() {
        if (prendaSeleccionada == null) {
            mostrarAlerta("Error", "Selecciona una prenda de la tabla.");
            return;
        }
        String resultadoReglasDeNegocio = this.reglasDeNegocio();
        if (!resultadoReglasDeNegocio.equals("")) {
            mostrarAlerta("Error", resultadoReglasDeNegocio);
            return;
        }
        try {
            long id = prendaSeleccionada.getId();
            Prenda prendaActualizar = construirPrendaDesdeFormulario(id);

            Alert actualizarAlerta = new Alert(Alert.AlertType.CONFIRMATION);
            actualizarAlerta.setTitle("Confirmar actualización");
            actualizarAlerta.setHeaderText("¿Estás seguro de actualizar '" + prendaSeleccionada.getDescripcion() + "'?");
            actualizarAlerta.setContentText("Los cambios se guardarán en la base de datos.");

            Optional<ButtonType> resultado = actualizarAlerta.showAndWait();

            if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
                repo.actualizarPrenda(id, prendaActualizar);
                limpiarFormulario();
                cargarTabla();
            }

        } catch (NumberFormatException e) {
            mostrarAlerta("Dato inválido", "El stock debe ser un número entero y el precio un número decimal (ej: 25000.0).");
        } catch (IllegalArgumentException e) {
            mostrarAlerta("Dato inválido", e.getMessage());
        } catch (PrendasDaoException e) {
            mostrarAlerta("Error de base de datos", e.getMessage());
        }
    }

    @FXML
    public void eliminarPrenda(ActionEvent actionEvent) {
        if (prendaSeleccionada == null) {
            mostrarAlerta("Error", "Selecciona una prenda de la tabla.");
            return;
        }
        // Configurar el cuadro de diálogo de confirmación
        Alert eliminarAlerta = new Alert(Alert.AlertType.CONFIRMATION);
        eliminarAlerta.setTitle("Confirmar eliminación");
        eliminarAlerta.setHeaderText("¿Estás seguro de eliminar '" + prendaSeleccionada.getDescripcion() + "'?");
        eliminarAlerta.setContentText("Esta acción no se puede deshacer.");

        // Mostrar alerta y esperar respuesta (la ejecución se pausa aquí)
        Optional<ButtonType> resultado = eliminarAlerta.showAndWait();

        // Evaluar si el usuario presionó "Aceptar" (OK)
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            try {
                repo.eliminarPrendaPorId(prendaSeleccionada.getId());
                limpiarFormulario();
                cargarTabla();
            } catch (PrendasDaoException e) {
                mostrarAlerta("Error de base de datos", e.getMessage());
            }
        }
    }

    // Mostrar por ID.
    @FXML
    public void buscarPorId() {
        try {
            long id = Long.parseLong(txtBuscarId.getText().trim());
            Prenda encontrada = repo.obtenerPrendaPorId(id);

            if (encontrada == null) {
                mostrarAlerta("Sin resultados", "No existe una prenda con ID " + id + ".");
                return;
            }
            tablePrendas.getSelectionModel().clearSelection();
            cargarPrendaEnFormulario(encontrada);

        } catch (NumberFormatException e) {
            mostrarAlerta("Dato inválido", "El ID debe ser un número entero (ej: 1).");
        } catch (PrendasDaoException e) {
            mostrarAlerta("Error de base de datos", e.getMessage());
        }
    }

    //  crear prenda.
    private Prenda construirPrendaDesdeFormulario(long id) {
        String descripcion = txtDescripcion.getText().trim();
        int stock = Integer.parseInt(txtStock.getText().trim());
        double precio = Double.parseDouble(txtPrecio.getText().trim());
        boolean esDeTemporada = chkTemporada.isSelected();
        String tipo = cmbTipo.getValue();
        boolean flagEspecial = chkEspecial.isSelected();
        String opcion = cmbOpcion.getValue();

        Prenda prenda;
        if ("Polera".equals(tipo)) {
            prenda = new Polera(id, esDeTemporada, descripcion, stock, precio, flagEspecial, opcion);
        } else {
            prenda = new Pantalon(id, esDeTemporada, descripcion, stock, precio, flagEspecial, opcion);
        }
        //retornar prenda
        return prenda;
    }

    @FXML
    public void limpiarFormulario() {
        prendaSeleccionada = null;
        txtDescripcion.clear();
        txtStock.clear();
        txtPrecio.clear();
        txtBuscarId.clear();
        chkTemporada.setSelected(false);
        cmbTipo.setDisable(false);
        cmbTipo.getSelectionModel().selectFirst();
        cmbOpcion.setValue(null);
        chkEspecial.setSelected(false);
        tablePrendas.getSelectionModel().clearSelection();

        lblModo.setText("Modo: Nueva Prenda");
        btnGuardar.setDisable(false);
        btnActualizar.setDisable(true);
        btnEliminar.setDisable(true);
    }

    private void cargarTabla() {
        try {
            List<Prenda> lista = repo.obtenerPrendas();
            tablePrendas.setItems(FXCollections.observableArrayList(lista));
        } catch (PrendasDaoException e) {
            mostrarAlerta("Error de base de datos", e.getMessage());
        }
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    //validaciones
    private String reglasDeNegocio() {
        String mensaje = "";
        // Descripcion no vacia
        String descripcion = txtDescripcion.getText().trim();
        if (descripcion.isEmpty()) {
            mensaje += "La descripción no puede estar vacía.\n";
        } else if (descripcion.length() > 100) {
            mensaje += "La descripción no puede superar los 100 caracteres.\n";
        }
        // Stock entero mayor o igual a 0
        int stock = -1;
        try {
            stock = Integer.parseInt(txtStock.getText().trim());
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
        }
        if (stock < 0) {
            mensaje += "El stock debe ser un número entero mayor o igual a 0.\n";
        }
        // Precio mayor a 0
        double precio = -1;
        try {
            precio = Double.parseDouble(txtPrecio.getText().trim());
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
        }
        if (precio <= 0) {
            mensaje += "El precio debe ser un número mayor a 0." +
                    "\n";
        }
        // Tipo seleccionado y opción validada contra la lista de opciones
        String tipo = cmbTipo.getValue();
        String opcion = cmbOpcion.getValue();
        if (tipo == null) {
            mensaje += "Debes seleccionar un tipo de prenda.\n";
        } else if ("Polera".equals(tipo) && (opcion == null || !Polera.TALLAS.contains(opcion))) {
            mensaje += "Debes seleccionar una talla válida: " + Polera.TALLAS + ".\n";
        } else if ("Pantalón".equals(tipo) && (opcion == null || !Pantalon.CORTES.contains(opcion))) {
            mensaje += "Debes seleccionar un corte válido: " + Pantalon.CORTES + ".\n";
        }
        return mensaje;
    }
}
