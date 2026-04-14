package vista;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import controlador.Coordinador;

public class VentanaAcercaDe extends JDialog implements ActionListener {

    private static final long serialVersionUID = 1L;

    private Coordinador miCoordinador;

    private JButton btnCerrar;

    public VentanaAcercaDe(VentanaFormulario ventanaFormulario, boolean modal) {
        super(ventanaFormulario, modal);
        setTitle("Acerca De — Información del Desarrollador");
        setSize(450, 380);
        getContentPane().setLayout(null);
        setLocationRelativeTo(null);
        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JLabel lblTitulo = new JLabel("INFORMACIÓN DEL DESARROLLADOR");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Lucida Grande", Font.BOLD, 14));
        lblTitulo.setBounds(0, 10, 440, 28);
        getContentPane().add(lblTitulo);

        JSeparator sep = new JSeparator();
        sep.setBounds(30, 45, 380, 5);
        getContentPane().add(sep);

        JLabel lbl1 = new JLabel("Desarrollador:");
        lbl1.setFont(new Font("Lucida Grande", Font.BOLD, 12));
        lbl1.setBounds(40, 60, 150, 25);
        getContentPane().add(lbl1);

        JLabel lbl1Val = new JLabel("Edwin Andrés Henao Acosta");
        lbl1Val.setBounds(200, 60, 220, 25);
        getContentPane().add(lbl1Val);

        JLabel lbl2 = new JLabel("Programa:");
        lbl2.setFont(new Font("Lucida Grande", Font.BOLD, 12));
        lbl2.setBounds(40, 95, 150, 25);
        getContentPane().add(lbl2);

        JLabel lbl2Val = new JLabel("Análisis y Desarrollo de Software");
        lbl2Val.setBounds(200, 95, 220, 25);
        getContentPane().add(lbl2Val);

        JLabel lbl3 = new JLabel("Fecha:");
        lbl3.setFont(new Font("Lucida Grande", Font.BOLD, 12));
        lbl3.setBounds(40, 130, 150, 25);
        getContentPane().add(lbl3);

        JLabel lbl3Val = new JLabel("Abril de 2026");
        lbl3Val.setBounds(200, 130, 220, 25);
        getContentPane().add(lbl3Val);

        JLabel lbl4 = new JLabel("Descripción:");
        lbl4.setFont(new Font("Lucida Grande", Font.BOLD, 12));
        lbl4.setBounds(40, 165, 150, 25);
        getContentPane().add(lbl4);

        JTextArea txtDesc = new JTextArea(
            "Aplicación para calcular y consultar el Índice"
          + "de Masa Corporal (IMC) de una persona."
          + "Desarrollada aplicando el patrón de diseño"
          + "MVC y Programación Orientada a Objetos (POO)."
        );
        txtDesc.setEditable(false);
        txtDesc.setLineWrap(true);
        txtDesc.setWrapStyleWord(true);
        txtDesc.setBackground(getContentPane().getBackground());
        txtDesc.setFont(new Font("Lucida Grande", Font.PLAIN, 11));
        txtDesc.setBounds(40, 190, 370, 70);
        getContentPane().add(txtDesc);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(160, 275, 120, 32);
        btnCerrar.addActionListener(this);
        getContentPane().add(btnCerrar);
    }

    public void setCoordinador(Coordinador miCoordinador) {
        this.miCoordinador = miCoordinador;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCerrar) {
            setVisible(false);
        }
    }
}