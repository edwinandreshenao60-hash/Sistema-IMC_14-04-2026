package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import controlador.Coordinador;
import modelo.dto.PersonaDTO;

public class VentanaFormulario extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private Coordinador miCoordinador;

    private JTextField txtNombre;
    private JTextField txtEdad;
    private JTextField txtPeso;
    private JTextField txtEstatura;
    private JLabel     lblResultado;
    private JButton    btnCalcular;
    private JButton    btnVerConsulta;
    private JButton    btnAcercaDe;
    private JButton    btnLimpiar;

    public VentanaFormulario() {
        setTitle("Sistema IMC — Registro de Datos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 470, 450);
        getContentPane().setLayout(null);
        setLocationRelativeTo(null);
        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JLabel lblTitulo = new JLabel("SISTEMA DE CÁLCULO DE IMC");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Lucida Grande", Font.BOLD, 16));
        lblTitulo.setBounds(0, 10, 460, 30);
        getContentPane().add(lblTitulo);

        JLabel lblSubtitulo = new JLabel("Ingrese los datos de la persona");
        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Lucida Grande", Font.PLAIN, 12));
        lblSubtitulo.setBounds(0, 42, 460, 20);
        getContentPane().add(lblSubtitulo);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(50, 80, 110, 25);
        getContentPane().add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(170, 80, 240, 28);
        getContentPane().add(txtNombre);

        JLabel lblEdad = new JLabel("Edad (años):");
        lblEdad.setBounds(50, 120, 110, 25);
        getContentPane().add(lblEdad);

        txtEdad = new JTextField();
        txtEdad.setBounds(170, 120, 240, 28);
        getContentPane().add(txtEdad);

        JLabel lblPeso = new JLabel("Peso (kg):");
        lblPeso.setBounds(50, 160, 110, 25);
        getContentPane().add(lblPeso);

        txtPeso = new JTextField();
        txtPeso.setBounds(170, 160, 240, 28);
        getContentPane().add(txtPeso);

        JLabel lblEstatura = new JLabel("Estatura (m):");
        lblEstatura.setBounds(50, 200, 110, 25);
        getContentPane().add(lblEstatura);

        txtEstatura = new JTextField();
        txtEstatura.setBounds(170, 200, 240, 28);
        getContentPane().add(txtEstatura);

        btnCalcular = new JButton("Calcular IMC y Guardar");
        btnCalcular.setBounds(50, 250, 360, 32);
        btnCalcular.addActionListener(this);
        getContentPane().add(btnCalcular);

        lblResultado = new JLabel("Complete los campos y haga clic en Calcular");
        lblResultado.setBounds(50, 290, 370, 25);
        getContentPane().add(lblResultado);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(50, 320, 360, 32);
        btnLimpiar.addActionListener(this);
        getContentPane().add(btnLimpiar);

        btnVerConsulta = new JButton("Ver Consulta");
        btnVerConsulta.setBounds(50, 360, 170, 32);
        btnVerConsulta.addActionListener(this);
        getContentPane().add(btnVerConsulta);

        btnAcercaDe = new JButton("Acerca De");
        btnAcercaDe.setBounds(240, 360, 170, 32);
        btnAcercaDe.addActionListener(this);
        getContentPane().add(btnAcercaDe);
    }

    public void setCoordinador(Coordinador miCoordinador) {
        this.miCoordinador = miCoordinador;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnCalcular) {
            procesarRegistro();

        } else if (e.getSource() == btnVerConsulta) {
            if (miCoordinador.hayPersonasRegistradas()) {
                miCoordinador.mostrarVentanaConsulta();
            } else {
                JOptionPane.showMessageDialog(null,
                    "Aún no hay datos registrados.\nPrimero ingrese y calcule sus datos.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            }

        } else if (e.getSource() == btnAcercaDe) {
            miCoordinador.mostrarVentanaAcercaDe();

        } else if (e.getSource() == btnLimpiar) {
            limpiarCampos();
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtEdad.setText("");
        txtPeso.setText("");
        txtEstatura.setText("");

        txtNombre.setBackground(Color.white);
        txtEdad.setBackground(Color.white);
        txtPeso.setBackground(Color.white);
        txtEstatura.setBackground(Color.white);

        lblResultado.setText("Complete los campos y haga clic en Calcular");
        lblResultado.setForeground(Color.black);
    }

    private void procesarRegistro() {

        boolean nombreOk   = miCoordinador.validarNombre(txtNombre.getText());
        boolean edadOk     = miCoordinador.validarEdad(txtEdad.getText());
        boolean pesoOk     = miCoordinador.validarNumeroPositivo(txtPeso.getText());
        boolean estaturaOk = miCoordinador.validarNumeroPositivo(txtEstatura.getText());

        marcarCampo(nombreOk,   txtNombre);
        marcarCampo(edadOk,     txtEdad);
        marcarCampo(pesoOk,     txtPeso);
        marcarCampo(estaturaOk, txtEstatura);

        if (nombreOk && edadOk && pesoOk && estaturaOk) {

            String nombre   = txtNombre.getText().trim();
            int    edad     = Integer.parseInt(txtEdad.getText().trim());
            double peso     = Double.parseDouble(txtPeso.getText().trim());
            double estatura = Double.parseDouble(txtEstatura.getText().trim());

            double imc = miCoordinador.calcularIMC(peso, estatura);

            String clasificacion = miCoordinador.clasificarIMC(imc);
            String imcFormateado = miCoordinador.formatearIMC(imc);

            PersonaDTO miPersona = new PersonaDTO();
            miPersona.setNombre(nombre);
            miPersona.setEdad(edad);
            miPersona.setPeso(peso);
            miPersona.setEstatura(estatura);
            miPersona.setImc(imc);
            miPersona.setClasificacion(clasificacion);

            String respuesta = miCoordinador.registrarPersona(miPersona);

            if (respuesta.equals("ok")) {
                lblResultado.setForeground(Color.blue);
                lblResultado.setText("IMC: " + imcFormateado
                    + " kg/m²  |  Clasificación: " + clasificacion + "  ✓ Guardado");
            } else {
                lblResultado.setForeground(Color.red);
                lblResultado.setText("No se pudo guardar. Intente de nuevo.");
            }

        } else {
            lblResultado.setForeground(Color.red);
            lblResultado.setText("Corrija los campos marcados en rojo.");
        }
    }

    private void marcarCampo(boolean esValido, JTextField campo) {
        if (esValido) {
            campo.setBackground(Color.white);
            campo.setForeground(Color.black);
        } else {
            campo.setBackground(new Color(255, 220, 220));
            campo.setForeground(Color.black);
        }
    }
}