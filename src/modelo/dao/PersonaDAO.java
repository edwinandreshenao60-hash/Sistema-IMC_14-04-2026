package modelo.dao;

import java.util.ArrayList;
import controlador.Coordinador;
import modelo.conexion.ConexionBD;
import modelo.dto.PersonaDTO;

public class PersonaDAO {

    private Coordinador miCoordinador;

    public String registrarPersona(PersonaDTO persona) {
        ConexionBD.personasMap.put(persona.getNombre(), persona);
        return "ok";
    }

    public PersonaDTO consultarPersonaPorNombre(String nombre) {
        if (ConexionBD.personasMap.containsKey(nombre)) {
            return ConexionBD.personasMap.get(nombre);
        } else {
            return null;
        }
    }

    public ArrayList<PersonaDTO> consultarListaPersonas() {
        ArrayList<PersonaDTO> listaPersonas = new ArrayList<PersonaDTO>();
        for (PersonaDTO persona : ConexionBD.personasMap.values()) {
            listaPersonas.add(persona);
        }
        return listaPersonas;
    }

    public boolean hayPersonasRegistradas() {
        return !ConexionBD.personasMap.isEmpty();
    }

    public void setCoordinador(Coordinador miCoordinador) {
        this.miCoordinador = miCoordinador;
    }
}