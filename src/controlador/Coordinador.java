package controlador;

import java.util.ArrayList;
import modelo.Procesos;
import modelo.conexion.ConexionBD;
import modelo.dao.PersonaDAO;
import modelo.dto.PersonaDTO;
import vista.VentanaAcercaDe;
import vista.VentanaConsulta;
import vista.VentanaFormulario;

public class Coordinador {

    private VentanaFormulario ventanaFormulario;
    private VentanaConsulta   ventanaConsulta;
    private VentanaAcercaDe   ventanaAcercaDe;

    private Procesos   misProcesos;
    private PersonaDAO miPersonaDAO;
    private ConexionBD miConexionBD;

    public void setVentanaFormulario(VentanaFormulario ventanaFormulario) {
        this.ventanaFormulario = ventanaFormulario;
    }

    public void setVentanaConsulta(VentanaConsulta ventanaConsulta) {
        this.ventanaConsulta = ventanaConsulta;
    }

    public void setVentanaAcercaDe(VentanaAcercaDe ventanaAcercaDe) {
        this.ventanaAcercaDe = ventanaAcercaDe;
    }

    public void setProcesos(Procesos misProcesos) {
        this.misProcesos = misProcesos;
    }

    public void setMiPersonaDAO(PersonaDAO miPersonaDAO) {
        this.miPersonaDAO = miPersonaDAO;
    }

    public void setMiConexionBD(ConexionBD miConexionBD) {
        this.miConexionBD = miConexionBD;
    }

    public void mostrarVentanaFormulario() {
        ventanaFormulario.setVisible(true);
    }

    public void mostrarVentanaConsulta() {
        
    	ventanaConsulta.cargarListaPersonas();
        ventanaConsulta.setVisible(true);
    }

    public void mostrarVentanaAcercaDe() {
        ventanaAcercaDe.setVisible(true);
    }

    public boolean validarNombre(String valor) {
        return misProcesos.validarNombre(valor);
    }

    public boolean validarNumeroPositivo(String valor) {
        return misProcesos.validarNumeroPositivo(valor);
    }

    public boolean validarEdad(String valor) {
        return misProcesos.validarEdad(valor);
    }

    public double calcularIMC(double peso, double estatura) {
        return misProcesos.calcularIMC(peso, estatura);
    }

    public String clasificarIMC(double imc) {
        return misProcesos.clasificarIMC(imc);
    }

    public String formatearIMC(double imc) {
        return misProcesos.formatearIMC(imc);
    }

    public String registrarPersona(PersonaDTO persona) {
        return miPersonaDAO.registrarPersona(persona);
    }

    public ArrayList<PersonaDTO> consultarListaPersonas() {
        return miPersonaDAO.consultarListaPersonas();
    }

    public boolean hayPersonasRegistradas() {
        return miPersonaDAO.hayPersonasRegistradas();
    }
}