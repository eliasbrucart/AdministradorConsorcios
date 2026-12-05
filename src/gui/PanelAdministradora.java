package gui;

import entidades.Administradora;
import entidades.Edificio;
import org.h2.util.json.JSONValidationTargetWithoutUniqueKeys;
import service.ServiceAdministradora;
import service.ServiceException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class PanelAdministradora extends JPanel {
    private PanelEdificio panelEdificio;

    private JButton btnAgregarAdministradora;
    private JButton btnEditarAdministradora;
    private JButton btnEliminarAdministradora;

    private Administradora administradoraConsultada;
    private ServiceAdministradora serviceAdministradora;

    private JPanel panelLabels;
    private JLabel nombreAdministradora;
    private JLabel direccionAdministradora;
    private JLabel telefonoAdministradora;

    private JPanel panelAgregar;
    private JTextField nombreAdministradoraAgregar = new JTextField(10);
    private JTextField direccionAdministradoraAgregar = new JTextField(10);
    private JTextField telefonoAdministradoraAgregar = new JTextField(15);
    private JTextField cuitAdministradoraAgregar = new JTextField(15);

    private JPanel panelEditar;
    private JTextField idAdministradoraEditar = new JTextField(10);
    private JTextField nombreAdministradoraEditar = new JTextField(10);
    private JTextField direccionAdministradoraEditar = new JTextField(10);
    private JTextField telefonoAdministradoraEditar = new JTextField(15);
    private JTextField cuitAdministradoraEditar = new JTextField(15);

    private JPanel panelEliminar;
    private JTextField idAdministradoraEliminar = new JTextField(10);
    private JTextField nombreAdministradoraEliminar = new JTextField(10);
    private JTextField direccionAdministradoraEliminar = new JTextField(10);
    private JTextField telefonoAdministradoraEliminar = new JTextField(10);
    private JTextField cuitAdministradoraEliminar = new JTextField(10);


    public PanelAdministradora(PanelEdificio panelEdificio){
        this.panelEdificio = panelEdificio;

        serviceAdministradora = new ServiceAdministradora();
        administradoraConsultada = new Administradora();
        nombreAdministradora = new JLabel();
        direccionAdministradora = new JLabel();
        telefonoAdministradora = new JLabel();
        try{
            administradoraConsultada = serviceAdministradora.consultarAdministradora();
            //nombreAdministradora.setText(administradoraConsultada.getNombre());
            nombreAdministradora.setText("Nombre: " + administradoraConsultada.getNombre());
            direccionAdministradora.setText("Direccion: " + administradoraConsultada.getDireccion());
            telefonoAdministradora.setText("Telefono: " + administradoraConsultada.getTelefono());
        }catch(ServiceException e){
            JOptionPane.showMessageDialog(
                    this,
                    "Error al consultar la administradora " + e.getMessage()
            );
        }

        btnAgregarAdministradora = new JButton("Agregar Adm");
        btnEditarAdministradora = new JButton("Editar Adm");
        btnEliminarAdministradora = new JButton("Eliminar Adm");

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        panelLabels = new JPanel();
        panelLabels.setLayout(new BoxLayout(panelLabels, BoxLayout.X_AXIS));
        panelLabels.add(nombreAdministradora);
        panelLabels.add(Box.createHorizontalStrut(10));
        panelLabels.add(direccionAdministradora);
        panelLabels.add(Box.createHorizontalStrut(10));
        panelLabels.add(telefonoAdministradora);

        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.X_AXIS));
        panelBotones.add(btnAgregarAdministradora);
        panelBotones.add(Box.createHorizontalStrut(10));
        panelBotones.add(btnEditarAdministradora);
        panelBotones.add(Box.createHorizontalStrut(10));
        panelBotones.add(btnEliminarAdministradora);

        add(panelLabels);
        add(Box.createVerticalStrut(20)); // Espacio vertical de separación
        add(panelBotones);

        this.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 20, 0));
    }

    public void armarPanelAgregar(){
        panelAgregar = new JPanel(new GridLayout(10, 15, 8, 8));

        panelAgregar.add(new JLabel("Nombre: "));
        panelAgregar.add(nombreAdministradoraAgregar);
        panelAgregar.add(new JLabel("Direccion: "));
        panelAgregar.add(direccionAdministradoraAgregar);
        panelAgregar.add(new JLabel("Telefono: "));
        panelAgregar.add(telefonoAdministradoraAgregar);
        panelAgregar.add(new JLabel("Cuit: "));
        panelAgregar.add(cuitAdministradoraAgregar);
    }

    public void armarPanelEditar(){
        panelEditar = new JPanel(new GridLayout(10, 15, 8, 8));

        panelAgregar.add(new JLabel("ID: "));
        idAdministradoraEditar.setEditable(false);
        panelEditar.add(idAdministradoraEditar);
        panelEditar.add(new JLabel("Nombre: "));
        panelEditar.add(nombreAdministradoraEditar);
        panelEditar.add(new JLabel("Direccion: "));
        panelEditar.add(direccionAdministradoraEditar);
        panelEditar.add(new JLabel("Telefono: "));
        panelEditar.add(telefonoAdministradoraEditar);
        panelEditar.add(new JLabel("Cuit: "));
        panelEditar.add(cuitAdministradoraEditar);

        try{
            Administradora administradoraConsultada = new Administradora();
            administradoraConsultada = serviceAdministradora.consultarAdministradora();

            idAdministradoraEditar.setText(String.valueOf(administradoraConsultada.getId()));
            nombreAdministradoraEditar.setText(administradoraConsultada.getNombre());
            direccionAdministradoraEditar.setText(administradoraConsultada.getDireccion());
            telefonoAdministradoraEditar.setText(String.valueOf(administradoraConsultada.getTelefono()));
            cuitAdministradoraEditar.setText(String.valueOf(administradoraConsultada.getCuit()));
            //nombreAdministradora.setText(administradoraConsultada.getNombre());
        }catch(ServiceException d){
            JOptionPane.showMessageDialog(
                    panelEdificio,
                    "Error al consultar la administradora " + d.getMessage()
            );
        }
    }

    void armarPanelEliminar(){
        panelEliminar = new JPanel(new GridLayout(10, 15, 8, 8));

        panelEliminar.add(new JLabel("ID: "));
        //idAdministradoraEditar.setText("1");
        idAdministradoraEliminar.setEditable(false);
        panelEliminar.add(idAdministradoraEliminar);
        panelEliminar.add(new JLabel("Nombre: "));
        panelEliminar.add(nombreAdministradoraEliminar);
        panelEliminar.add(new JLabel("Direccion: "));
        panelEliminar.add(direccionAdministradoraEliminar);
        panelEliminar.add(new JLabel("Telefono: "));
        panelEliminar.add(telefonoAdministradoraEliminar);
        panelEliminar.add(new JLabel("Cuit: "));
        panelEliminar.add(cuitAdministradoraEliminar);

        try{
            Administradora administradoraConsultada = new Administradora();
            administradoraConsultada = serviceAdministradora.consultarAdministradora();

            idAdministradoraEliminar.setText(String.valueOf(administradoraConsultada.getId()));
            nombreAdministradoraEliminar.setText(administradoraConsultada.getNombre());
            direccionAdministradoraEliminar.setText(administradoraConsultada.getDireccion());
            telefonoAdministradoraEliminar.setText(String.valueOf(administradoraConsultada.getTelefono()));
            cuitAdministradoraEliminar.setText(String.valueOf(administradoraConsultada.getCuit()));
            //nombreAdministradora.setText(administradoraConsultada.getNombre());
        }catch(ServiceException d){
            JOptionPane.showMessageDialog(
                    panelEdificio,
                    "Error al consultar la administradora " + d.getMessage()
            );
        }
    }



    public void actionBtnAgregarAdministradora(){
        btnAgregarAdministradora.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int opcion = JOptionPane.showConfirmDialog(
                        panelEdificio,
                        panelAgregar,
                        "Agregar Administradora",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

                if(opcion == JOptionPane.OK_OPTION){
                    String nombreAdministradora = nombreAdministradoraAgregar.getText();
                    String direccionAdministradora = direccionAdministradoraAgregar.getText();
                    long telefonoAdministradora = Long.parseLong(telefonoAdministradoraAgregar.getText());
                    long cuitAdministradora = Long.parseLong(cuitAdministradoraAgregar.getText());

                    Object[] data = new Object[4];
                    data[0] = nombreAdministradora;
                    data[1] = direccionAdministradora;
                    data[2] = telefonoAdministradora;
                    data[3] = cuitAdministradora;

                    try {
                        serviceAdministradora.agregarAdministradora(data);
                        JOptionPane.showMessageDialog(
                                panelEdificio,
                                "Administradora agregada con exito!"
                        );

                    } catch (ServiceException d) {
                        JOptionPane.showMessageDialog(
                                panelEdificio,
                                "Error al agregar la administradora" + d.getMessage()
                        );
                    }
                }

                actualizarPanelAdministradora(panelEdificio);
                actualizarPanelEliminar(panelEdificio);
                actualizarPanelEditar(panelEdificio);
            }
        });
    }

    public void actionBtnEditarAdministradora(){
        btnEditarAdministradora.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int opcion = JOptionPane.showConfirmDialog(
                        panelEdificio,
                        panelEditar,
                        "Editar Administradora",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

                if(opcion == JOptionPane.OK_OPTION){
                    int idAdministradoraNuevo = Integer.parseInt(idAdministradoraEditar.getText());
                    String nombreAdministradoraNuevo = nombreAdministradoraEditar.getText();
                    String direccionAdministradoraNuevo = direccionAdministradoraEditar.getText();
                    long telefonoAdministradoraNuevo = Long.parseLong(telefonoAdministradoraEditar.getText());
                    long cuitAdministradoraNuevo = Long.parseLong(cuitAdministradoraEditar.getText());

                    Object[] data = new Object[5];
                    data[0] = idAdministradoraNuevo;
                    data[1] = nombreAdministradoraNuevo;
                    data[2] = direccionAdministradoraNuevo;
                    data[3] = telefonoAdministradoraNuevo;
                    data[4] = cuitAdministradoraNuevo;

                    try{
                        serviceAdministradora.modificarAdministradora(data);
                        JOptionPane.showMessageDialog(
                                panelEdificio,
                                "Administradora editada con exito!"
                        );

                        //nombreAdministradora.setText(administradoraConsultada.getNombre());
                    }catch(ServiceException d){
                        JOptionPane.showMessageDialog(
                                panelEdificio,
                                "Error al modificar la administradora " + d.getMessage()
                        );
                    }

                    actualizarPanelAdministradora(panelEdificio);
                    actualizarPanelEliminar(panelEdificio);
                }
            }
        });
    }

    public void actionBtnEliminarAdministradora(){
        btnEliminarAdministradora.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int opcion = JOptionPane.showConfirmDialog(
                        panelEdificio,
                        panelEliminar,
                        "Eliminar Administradora",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

                if(opcion == JOptionPane.OK_OPTION){
                    int idEliminarAdministradora= Integer.parseInt(idAdministradoraEliminar.getText());

                    try {
                        serviceAdministradora.eliminar(idEliminarAdministradora);
                        JOptionPane.showMessageDialog(
                                panelEdificio,
                                "Administradora eliminada con exito!"
                        );

                    } catch (ServiceException d) {
                        JOptionPane.showMessageDialog(
                                panelEdificio,
                                "Error al eliminar la administradora" + d.getMessage()
                        );
                    }

                    actualizarPanelAdministradora(panelEdificio);
                    actualizarPanelEditar(panelEdificio);
                }
            }
        });
    }

    private void actualizarPanelAdministradora(JPanel panelEdificio) {
        try {
            administradoraConsultada = serviceAdministradora.consultarAdministradora();
            //nombreAdministradora.setText(administradoraConsultada.getNombre());
            nombreAdministradora.setText("Nombre: " + administradoraConsultada.getNombre());
            direccionAdministradora.setText("Direccion: " + administradoraConsultada.getDireccion());
            telefonoAdministradora.setText("Telefono: " + administradoraConsultada.getTelefono());
        } catch (ServiceException d) {
            JOptionPane.showMessageDialog(
                    panelEdificio,
                    "Error al consultar la administradora " + d.getMessage()
            );
        }
    }

    private void actualizarPanelEliminar(JPanel panelEdificio){
        try{
            Administradora administradoraConsultada = new Administradora();
            administradoraConsultada = serviceAdministradora.consultarAdministradora();

            idAdministradoraEliminar.setText(String.valueOf(administradoraConsultada.getId()));
            nombreAdministradoraEliminar.setText(administradoraConsultada.getNombre());
            direccionAdministradoraEliminar.setText(administradoraConsultada.getDireccion());
            telefonoAdministradoraEliminar.setText(String.valueOf(administradoraConsultada.getTelefono()));
            cuitAdministradoraEliminar.setText(String.valueOf(administradoraConsultada.getCuit()));
            //nombreAdministradora.setText(administradoraConsultada.getNombre());
        }catch(ServiceException d){
            JOptionPane.showMessageDialog(
                    panelEdificio,
                    "Error al consultar la administradora " + d.getMessage()
            );
        }
    }

    private void actualizarPanelEditar(JPanel panelEdificio){
        try{
            Administradora administradoraConsultada = new Administradora();
            administradoraConsultada = serviceAdministradora.consultarAdministradora();

            idAdministradoraEditar.setText(String.valueOf(administradoraConsultada.getId()));
            nombreAdministradoraEditar.setText(administradoraConsultada.getNombre());
            direccionAdministradoraEditar.setText(administradoraConsultada.getDireccion());
            telefonoAdministradoraEditar.setText(String.valueOf(administradoraConsultada.getTelefono()));
            cuitAdministradoraEditar.setText(String.valueOf(administradoraConsultada.getCuit()));
            //nombreAdministradora.setText(administradoraConsultada.getNombre());
        }catch(ServiceException d){
            JOptionPane.showMessageDialog(
                    panelEdificio,
                    "Error al consultar la administradora " + d.getMessage()
            );
        }
    }
}
