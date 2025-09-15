package org.example.views;

import org.example.dao.UsuarioDaoJdbc;
import org.example.db.Database;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Login extends JFrame {
    private JTextField txt_correo;
    private JPasswordField txt_contrasena;
    private JButton btn_login;
    private JButton btn_registrarUsuario;
    private JPanel panelMain;

    public Login() {

        super("Login"); // Título de la ventana


        setContentPane(panelMain);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 300);
        setLocationRelativeTo(null); // Centrar ventana

        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT now()")) {

            if (rs.next()) {
                System.out.println("Conexión exitosa ✅ " + rs.getTimestamp(1));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        btn_registrarUsuario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                FormularioRegistarUsuario form = new FormularioRegistarUsuario();
                form.setVisible(true); // Mostrar registro
            }
        });


        btn_login.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String correo = txt_correo.getText().trim();
                String contrasena = txt_contrasena.getText().trim();

                if (!correo.isEmpty() && !contrasena.isEmpty())
                {
                    UsuarioDaoJdbc daoJdbc = new UsuarioDaoJdbc();
                    boolean exito =daoJdbc.checkLogin(correo,contrasena.toCharArray());
                    if (exito) {
                        JOptionPane.showMessageDialog(Login.this, "Bienvenido");
                        FormularioContactos form = new FormularioContactos();
                        form.setVisible(true);
                        dispose();
                    }else {
                        JOptionPane.showMessageDialog(Login.this, "usuario o contraseña incorrecta");
                    }
                }else {
                    JOptionPane.showMessageDialog(Login.this, "todo los campos son necesarios");
                    dispose();
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login().setVisible(true));
    }
}
