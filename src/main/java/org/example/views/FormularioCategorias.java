package org.example.views;

import org.example.dao.CategoriaDaoJdbc;
import org.example.models.CategoriaModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.util.ArrayList;
import java.util.List;

public class FormularioCategorias extends JFrame {

    private CategoriaDaoJdbc daoCategoria = new CategoriaDaoJdbc();
    private JTabbedPane tabbedPane1;
    private JList jlistCategorias;
    private JTextField txt_nombreRegistro;
    private JButton btn_registar;
    private JTextField txt_anterior;
    private JTextField txt_nuevoNombre;
    private JButton btn_actualizar;
    private JPanel paneLista;
    private JPanel paneNuevo;
    private JPanel paneEditar;
    private JPanel main;
    private JButton refrescarButton;
    private DefaultListModel<CategoriaModel> modeloCategorias;
    private List<CategoriaModel> listCategorias = new ArrayList<>();

    private CategoriaModel categoriaSeleccionada = null;

    public FormularioCategorias() {

        setContentPane(main);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(300, 400);
        setLocationRelativeTo(null); // Centrar ventana
    categoriaSeleccionada = new CategoriaModel();
    cargarCategorias();
    configurarMenuCategorias();


        btn_registar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombreCategoria = txt_nombreRegistro.getText().trim();
                if (nombreCategoria.isEmpty()){
                    JOptionPane.showMessageDialog(FormularioCategorias.this,"el campo nombre es requerido");
                    txt_nombreRegistro.requestFocus();
                    return;}
                 int registro =daoCategoria.insertar(nombreCategoria);
                if (registro>0){
                    JOptionPane.showMessageDialog(FormularioCategorias.this,"Registro Exitoso");
                    txt_nombreRegistro.setText("");
                    tabbedPane1.setSelectedIndex(0);
                    cargarCategorias();
                } else if (registro==-1) {
                    JOptionPane.showMessageDialog(FormularioCategorias.this,"El nombre de la categoria ya existe");
                }
            }
        });
        btn_actualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombreNuevo= txt_nuevoNombre.getText().trim();
                if (nombreNuevo.isEmpty()){
                    JOptionPane.showMessageDialog(FormularioCategorias.this,"es necesario agregar el nuevo nombre");
                    txt_nuevoNombre.requestFocus();
                    return;}
                categoriaSeleccionada.setNombreCategoria(nombreNuevo);
                daoCategoria.actualizar(categoriaSeleccionada);
                JOptionPane.showMessageDialog(FormularioCategorias.this,"Actualizado exitosamente");
                txt_nuevoNombre.setText("");
                txt_anterior.setText("");
                tabbedPane1.setSelectedIndex(0);
                cargarCategorias();
            }
        });
        refrescarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cargarCategorias();
            }
        });


        tabbedPane1.addChangeListener(e -> {
            int selectedIndex = tabbedPane1.getSelectedIndex();
            if (selectedIndex == 0 || selectedIndex == 1) {
                txt_nuevoNombre.setText("");
                txt_anterior.setText("");
                categoriaSeleccionada=null;
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormularioCategorias().setVisible(true));
    }

    private void cargarCategorias() {
        modeloCategorias = new DefaultListModel<>();
        listCategorias.clear();
        listCategorias = daoCategoria.listCategorias();

        for (CategoriaModel c : listCategorias) {
            modeloCategorias.addElement(c);
        }
        jlistCategorias.setModel(modeloCategorias);
        jlistCategorias.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list,
                                                          Object value,
                                                          int index,
                                                          boolean isSelected,
                                                          boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof CategoriaModel) {
                    setText(((CategoriaModel) value).getNombreCategoria());
                }
                return this;
            }
        });
    }

    private void configurarMenuCategorias() {
        JPopupMenu menu = new JPopupMenu();

        JMenuItem itemNuevo = new JMenuItem("Nuevo");
        JMenuItem itemEditar = new JMenuItem("Editar");
        JMenuItem itemEliminar = new JMenuItem("Eliminar");

        menu.add(itemNuevo);
        menu.add(itemEditar);
        menu.add(itemEliminar);

        jlistCategorias.setComponentPopupMenu(menu);

        itemNuevo.addActionListener(e -> {
            tabbedPane1.setSelectedIndex(1);
        });

        itemEditar.addActionListener(e -> {
            categoriaSeleccionada = (CategoriaModel) jlistCategorias.getSelectedValue();
            if (categoriaSeleccionada != null) {
                txt_anterior.setText(categoriaSeleccionada.getNombreCategoria());
                tabbedPane1.setSelectedIndex(2); // mover a la pestaña de edición
            }
        });

        itemEliminar.addActionListener(e -> {
            CategoriaModel seleccionada = (CategoriaModel) jlistCategorias.getSelectedValue();
            if (seleccionada != null) {
                int opcion = JOptionPane.showConfirmDialog(this,
                        "¿Seguro que deseas eliminar la categoría '" + seleccionada.getNombreCategoria() + "'?",
                        "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
                if (opcion == JOptionPane.YES_OPTION) {
                    boolean eliminado = daoCategoria.eliminar(seleccionada.getIdCategoria());
                    if (eliminado){
                        System.out.println("id seleccionado: "+seleccionada.getIdCategoria());
                        JOptionPane.showMessageDialog(FormularioCategorias.this,"Eliminado Correctamente");
                        modeloCategorias.removeElement(seleccionada);
                    }else{JOptionPane.showMessageDialog(FormularioCategorias.this,"no se puede eliminar esta asociado a un contacto");}

                }
            }
        });
    }
}
