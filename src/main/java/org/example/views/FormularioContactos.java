package org.example.views;

import org.example.dao.CategoriaDaoJdbc;
import org.example.dao.ContactoDaoJdbc;
import org.example.models.CategoriaModel;
import org.example.models.ContactoModel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class FormularioContactos extends JFrame{
    private JPanel main;
    private JButton btn_refrescar_contactos;
    private JTable tableContactos;
    private JTextField txt_nombres;
    private JTextField txt_apellidos;
    private JTextField txt_correo;
    private JList list_seleccionados;
    private JComboBox comboBox_categorias;
    private JTextField txt_telefono;
    private JButton registrarButton;
    private JButton btn_refrescar_categorias;
    private JButton gestionarCategoriasButton;
    private JTabbedPane tabbedPane1;
    CategoriaDaoJdbc daoCategoria = new CategoriaDaoJdbc();
    ContactoDaoJdbc  daoContacto = new ContactoDaoJdbc();
    List<CategoriaModel> listCategorias;
    List<ContactoModel> listContactos;
    List<Integer> seleccionados;
    private DefaultListModel<String> modeloLista;

    public FormularioContactos() {


        setContentPane(main);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null); // Centrar ventana


        //cargar las categorias
        daoCategoria.listCategorias();
        listCategorias = new ArrayList<>();
        listContactos = new ArrayList<>();
        seleccionados = new ArrayList<>();
        modeloLista = new DefaultListModel<>();
        list_seleccionados.setModel(modeloLista);

        //cargar los contactos
        cargarContactosEnTabla();

        listCategorias.addAll(daoCategoria.listCategorias());
        for (CategoriaModel c : listCategorias) {
            comboBox_categorias.addItem(c);
        }

        registrarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombres = txt_nombres.getText().trim();
                String apellidos = txt_apellidos.getText().trim();
                String correo = txt_correo.getText().trim();
                String telefono = txt_telefono.getText().trim();

                if (nombres.isEmpty()){
                    JOptionPane.showMessageDialog(FormularioContactos.this, "Los nombres son obligatorios");
                    txt_nombres.requestFocus();
                    return;
                }
                if (apellidos.isEmpty()){
                    JOptionPane.showMessageDialog(FormularioContactos.this, "Los apellidos son obligatorios");
                    txt_apellidos.requestFocus();
                    return;
                }
                if (!correo.contains("@") || correo.isEmpty()){
                    JOptionPane.showMessageDialog(FormularioContactos.this, "El formato del correo no cumple los estándares, falta el @");
                    txt_correo.requestFocus();
                    return;
                }
                if (telefono.isEmpty() || telefono.length() < 8 || !telefono.matches("\\d+")) {
                    JOptionPane.showMessageDialog(FormularioContactos.this,
                            "El número de teléfono debe contener solo dígitos y tener al menos 8 números");
                    txt_telefono.requestFocus();
                    return;
                }
                // Crear el modelo
                ContactoModel newContact = new ContactoModel();
                newContact.setNombre(nombres);
                newContact.setApellido(apellidos);
                newContact.setCorreo(correo);
                newContact.setNumeroTelefonico(telefono);
                // Insertar
                ContactoModel registrado = daoContacto.insertar(newContact, seleccionados);
                // Verificar si se insertó
                if (registrado.getId() > 0) {
                    JOptionPane.showMessageDialog(FormularioContactos.this, "Contacto registrado exitosamente");
                    limpiarFormulario();
                    cargarContactosEnTabla();
                } else {
                    JOptionPane.showMessageDialog(FormularioContactos.this, "No se pudo registrar el contacto");
                }
            }
        });

        btn_refrescar_categorias.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listCategorias.clear();
                listCategorias.addAll(daoCategoria.listCategorias());
                comboBox_categorias.removeAllItems();
                for (CategoriaModel c : listCategorias) {
                    comboBox_categorias.addItem(c);
                }
                seleccionados.clear();
               modeloLista.clear();
            }
        });
        comboBox_categorias.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    CategoriaModel seleccionada = (CategoriaModel) comboBox_categorias.getSelectedItem();
                    if (seleccionada != null && !seleccionados.contains(seleccionada.getIdCategoria())) {
                        // Guardar el ID
                        seleccionados.add(seleccionada.getIdCategoria());
                        // Mostrar solo el nombre en el JList
                        modeloLista.addElement(seleccionada.getNombreCategoria());
                    }
                }
            }
        });


        list_seleccionados.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = list_seleccionados.locationToIndex(e.getPoint());
                    if (index >= 0) {
                        String nombre = modeloLista.getElementAt(index);
                        // Buscar ID en listCategorias
                        Integer idAEliminar = null;
                        for (CategoriaModel c : listCategorias) {
                            if (c.getNombreCategoria().equals(nombre)) {
                                idAEliminar = c.getIdCategoria(); // o getIdCategoria()
                                break;
                            }
                        }
                        if (idAEliminar != null) {
                            seleccionados.remove(idAEliminar);
                        }
                        modeloLista.remove(index);
                    }
                }
            }
        });
        btn_refrescar_contactos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cargarContactosEnTabla();
            }
        });
        gestionarCategoriasButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
        gestionarCategoriasButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                FormularioCategorias formularioCategorias = new FormularioCategorias();
                formularioCategorias.setVisible(true);
            }
        });
    }

    private void limpiarFormulario() {
        // Limpiar cajas de texto
        txt_nombres.setText("");
        txt_apellidos.setText("");
        txt_correo.setText("");
        txt_telefono.setText("");
        // Limpiar seleccionados
        seleccionados.clear();
        modeloLista.clear();
        // devolver el combo a la primera opción
        if (comboBox_categorias.getItemCount() > 0) {
            comboBox_categorias.setSelectedIndex(0);
        }
    }


    private void cargarContactosEnTabla() {
        String[] columnas = {"ID", "Nombres", "Apellidos", "Correo", "Teléfono","estado"};
        DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0);
        listContactos.clear();
        listContactos = daoContacto.listarTodos();
        for (ContactoModel c : listContactos) {
            Object[] fila = {
                    c.getId(),
                    c.getNombre(),
                    c.getApellido(),
                    c.getCorreo(),
                    c.getNumeroTelefonico(),
                    c.isActivo()
            };
            modeloTabla.addRow(fila);
        }
        tableContactos.setModel(modeloTabla);
    }
}
