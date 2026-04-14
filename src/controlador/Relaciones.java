package controlador;

import modelo.Procesos;
import modelo.conexion.ConexionBD;
import modelo.dao.PersonaDAO;
import vista.VentanaAcercaDe;
import vista.VentanaConsulta;
import vista.VentanaFormulario;

public class Relaciones {

    public Relaciones() {

        VentanaFormulario ventanaFormulario = new VentanaFormulario();
        VentanaConsulta   ventanaConsulta   = new VentanaConsulta(ventanaFormulario, true);
        VentanaAcercaDe   ventanaAcercaDe   = new VentanaAcercaDe(ventanaFormulario, true);

        Procesos   misProcesos   = new Procesos();
        PersonaDAO miPersonaDAO  = new PersonaDAO();
        ConexionBD miConexionBD  = new ConexionBD();

        Coordinador miCoordinador = new Coordinador();

        ventanaFormulario.setCoordinador(miCoordinador);
        ventanaConsulta.setCoordinador(miCoordinador);
        ventanaAcercaDe.setCoordinador(miCoordinador);

        misProcesos.setCoordinador(miCoordinador);
        miPersonaDAO.setCoordinador(miCoordinador);
        miConexionBD.setCoordinador(miCoordinador);

        miCoordinador.setVentanaFormulario(ventanaFormulario);
        miCoordinador.setVentanaConsulta(ventanaConsulta);
        miCoordinador.setVentanaAcercaDe(ventanaAcercaDe);

        miCoordinador.setProcesos(misProcesos);
        miCoordinador.setMiPersonaDAO(miPersonaDAO);
        miCoordinador.setMiConexionBD(miConexionBD);

        miCoordinador.mostrarVentanaFormulario();
    }
}