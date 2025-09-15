package org.example.views;

import org.example.dao.ContactoDaoJdbc;
import org.example.dao.UsuarioDaoJdbc;
import org.example.models.ContactoModel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class FormularioRegistarUsuario extends JFrame {
    private JTextField txt_nombres;
    private JTextField txt_apellidos;
    private JButton btn_registrar;
    private JTextField text_usuario;
    private JTextField text_contrasena;
    private JPanel panelMain;

    public FormularioRegistarUsuario() {

        setContentPane(panelMain);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 600);
        setLocationRelativeTo(null); // Centrar ventana

        UsuarioDaoJdbc dao = new UsuarioDaoJdbc();


        btn_registrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombres = txt_nombres.getText().trim();
                String apellidos = txt_apellidos.getText().trim();
                String correo = text_usuario.getText().trim();
                String contraseña = text_contrasena.getText().trim();

                if (!nombres.isEmpty() && !apellidos.isEmpty() && !correo.isEmpty() &&!contraseña.isEmpty()) {

                    UsuarioDaoJdbc dao = new UsuarioDaoJdbc();
                    String result =  dao.insertar(nombres,apellidos,correo,contraseña.toCharArray());
                    System.out.println("creado con exito: "+result);
                    if (result.contains("Usuario insertado con ID")) {
                        JOptionPane.showMessageDialog(FormularioRegistarUsuario.this, "usuario registrado correctamente");
                        dispose();
                    }
                }else {
                    JOptionPane.showMessageDialog(FormularioRegistarUsuario.this, "Todos los campos son obligatorios");

                }



            }
        });
        btn_registrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormularioRegistarUsuario().setVisible(true));
    }
}
