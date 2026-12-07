/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package nutricionalappfx.controlador;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import nutricionalappfx.dominio.PacienteDM;
import nutricionalappfx.dominio.contrato.IComunicacion;
import nutricionalappfx.dominio.pojo.Paciente;
import nutricionalappfx.modelo.dao.PacienteDAO;
import nutricionalappfx.utilidad.Utilidades;

/**
 * FXML Controller class
 *
 * @author smash
 */
public class FXMLAdministrarPacientesController implements Initializable {

    private int idNutriologo;
    
    @FXML
    private TableView<Paciente> tvPacientes;
    @FXML
    private Button btnBusqueda;
    @FXML
    private Button btnDarDeAlta;
    @FXML
    private Button btnEditar;
    @FXML
    private Button btnDarDeBaja;
    @FXML
    private ImageView btnRegresar;    
    @FXML
    private TextField tfBuscarPaciente;
    
    @FXML
    private TableColumn colCodigo;
    @FXML
    private TableColumn colNombre;
    @FXML
    private TableColumn colApellidoPaterno;
    @FXML
    private TableColumn colApellidoMaterno;
    @FXML
    private TableColumn colFechaNacimiento;
    @FXML
    private TableColumn<?, ?> colPeso;
    
    private ObservableList<Paciente> pacientes;
    private PacienteDM pacienteDM;
    private IComunicacion observador;
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        pacienteDM = new PacienteDM(new PacienteDAO());
    }    
    
    private void configurarColumnasTabla(){
        colCodigo.setCellValueFactory(new PropertyValueFactory("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory("nombre"));
        colApellidoPaterno.setCellValueFactory(new PropertyValueFactory("apellidoPaterno"));
        colApellidoMaterno.setCellValueFactory(new PropertyValueFactory("apellidoMaterno"));
        colFechaNacimiento.setCellValueFactory(new PropertyValueFactory("fechaNacimiento"));
        colPeso.setCellValueFactory(new PropertyValueFactory("pesoInicial"));
    }
    
    private void cargarInformacionTabla(){
        
        try{
            pacientes = FXCollections.observableArrayList();
            List<Paciente> pacientesDB = pacienteDM.obtenerPacientesNutriologo(idNutriologo);
            pacientes.addAll(pacientesDB);
            tvPacientes.setItems(pacientes);
        } catch (RuntimeException e){
            Utilidades.mostrarAlertaSimple("ERROR", e.getMessage(), Alert.AlertType.ERROR);
        }
    }
    
    public void recibirInformacion(int idNutriologo, IComunicacion observador){
        this.idNutriologo = idNutriologo;
        this.observador = observador;
        configurarColumnasTabla();
        cargarInformacionTabla();
    }
    
    private void cerrarVentana(){
        ((Stage) tvPacientes.getScene().getWindow()).close();
    }

    @FXML
    private void btnHandleRegresar(ActionEvent event) {
        String cadenaBusqueda = tfBuscarPaciente.getText();
        observador.obtenerResultadoObservador(cadenaBusqueda);
        cerrarVentana();
    }
}
