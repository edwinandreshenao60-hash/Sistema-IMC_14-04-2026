package vista;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;
import controlador.Coordinador;
import modelo.dto.PersonaDTO;

public class VentanaConsulta extends JDialog implements ActionListener {

    private static final long serialVersionUID = 1L;

    private Coordinador miCoordinador;

    private JTextArea  txtAreaResultado;
    private JButton    btnCerrar;
    private JButton    btnActualizar;

    public VentanaConsulta(VentanaFormulario ventanaFormulario, boolean modal) {
        super(ventanaFormulario, modal);
        setTitle("Consulta de Datos — IMC Registrados");
        setBounds(100, 100, 500, 460);
        getContentPane().setLayout(null);
        setLocationRelativeTo(null);
        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JLabel lblTitulo = new JLabel("DATOS REGISTRADOS");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Lucida Grande", Font.BOLD, 16));
        lblTitulo.setBounds(0, 10, 490, 30);
        getContentPane().add(lblTitulo);

        JLabel lblSubtitulo = new JLabel("Lista de personas con su IMC calculado y clasificación");
        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Lucida Grande", Font.PLAIN, 11));
        lblSubtitulo.setBounds(0, 42, 490, 18);
        getContentPane().add(lblSubtitulo);

        txtAreaResultado = new JTextArea();
        txtAreaResultado.setEditable(false);
        txtAreaResultado.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtAreaResultado.setLineWrap(true);
        txtAreaResultado.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(txtAreaResultado);
        scrollPane.setBounds(20, 68, 450, 270);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        getContentPane().add(scrollPane);

        btnActualizar = new JButton("Actualizar Lista");
        btnActualizar.setBounds(20, 355, 200, 32);
        btnActualizar.addActionListener(this);
        getContentPane().add(btnActualizar);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(270, 355, 200, 32);
        btnCerrar.addActionListener(this);
        getContentPane().add(btnCerrar);
    }

    public void cargarListaPersonas() {

        ArrayList<PersonaDTO> listaPersonas = miCoordinador.consultarListaPersonas();

        String mensaje = "";

        if (listaPersonas.size() > 0) {

            mensaje += "═══════════════════════════════════════════\n";
            mensaje += "  PERSONAS REGISTRADAS EN EL SISTEMA\n";
            mensaje += "═══════════════════════════════════════════\n\n";

            int contador = 1;
            for (PersonaDTO persona : listaPersonas) {
                mensaje += "  Registro #" + contador + "\n";
                mensaje += "  ───────────────────────────────────────\n";
                mensaje += "  Nombre       : " + persona.getNombre()   + "\n";
                mensaje += "  Edad         : " + persona.getEdad()     + " años\n";
                mensaje += "  Peso         : " + persona.getPeso()     + " kg\n";
                mensaje += "  Estatura     : " + persona.getEstatura() + " m\n";
                mensaje += "  IMC calculado: "
                         + String.format("%.2f", persona.getImc()) + " kg/m²\n";
                mensaje += "  Clasificación: " + persona.getClasificacion() + "\n\n";
                contador++;
            }

        } else {
            mensaje = "No hay personas registradas en el sistema.";
        }

        txtAreaResultado.setText(mensaje);
        txtAreaResultado.setCaretPosition(0);
    }

    public void setCoordinador(Coordinador miCoordinador) {
        this.miCoordinador = miCoordinador;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCerrar) {
            setVisible(false);
        } else if (e.getSource() == btnActualizar) {
            cargarListaPersonas();
        }
    }
}