package gui;

import DAO.DAOUnidad;
import entidades.Administradora;
import entidades.Edificio;
import entidades.Gestion;
import entidades.Unidad;
import service.*;

import gui.PanelGestion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import static java.awt.AWTEventMulticaster.add;

public class PanelEdificio extends JPanel{
    private PanelManager panelManager;
    private JPanel reporte;
    private JTable jTable;
    private JButton jbutton;
    private DefaultTableModel contenido;
    private JScrollPane scrollPane;
    private int idSeleccionado;
    private Edificio edificio;
    private Administradora administradora;

    public PanelEdificio(PanelManager panelManager){
        this.panelManager = panelManager;
        armarTabla();
    }

    public void armarTabla(){
        //diseño del propio JPanel
        setLayout(new BorderLayout());

        // agregar service de Edificio para consultar sus datos.
        ServiceEdificio serviceEdificio = new ServiceEdificio();
        ServiceAdministradora serviceAdministradora = new ServiceAdministradora();
        administradora = new Administradora();
        ServiceGestion serviceGestion = new ServiceGestion();
        //Edificio edificio = null;
        //ArrayList<Edificio> edificiosConsultados = new ArrayList<>();
        try{
            administradora.setEdificios(serviceAdministradora.consultarAdministradora().getEdificios());
            //Gestion gestion = serviceGestion.consultarGestion(idSeleccionado);
            //edificiosConsultados = serviceEdificio.consultarTodo();
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error al listar los edificios" + e.getMessage()
            );
        }
        String[] columnas = {"Identificador", "Nombre", "Dirección"};
        Object[][] datos = new Object[administradora.getEdificios().size()][3];
        for(int i = 0; i < administradora.getEdificios().size(); i++){
            edificio = administradora.getEdificios().get(i);

            datos[i][0] = edificio.getId();
            datos[i][1] = edificio.getNombre();
            datos[i][2] = edificio.getDireccion();
        }

        /*for(int i = 0; i < administradora.getEdificios().size(); i++){
            try{
                Gestion gestion = new Gestion();
                gestion = serviceGestion.consultarGestion(administradora.getEdificios().get(i).getId());
                administradora.getEdificios().get(i).setGestion(gestion);
            }catch (ServiceException e){
                //
            }
        }*/

        DefaultTableModel modelo = new DefaultTableModel(datos, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabla = new JTable(modelo);
        JScrollPane scrollPane = new JScrollPane(tabla);

        JPanel panelAcciones = new JPanel();
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnAgregar = new JButton("Agregar");
        //JButton btnGestionar = new JButton("Agregar Gestion");
        //JButton btnEditarGestion = new JButton("Editar Gestion");
        //JButton btnElimiarGestion = new JButton("Eliminar Gestion");
        btnEditar.setVisible(false); // Oculto por defecto
        btnEliminar.setVisible(false);
        btnAgregar.setVisible(true);
        //btnGestionar.setVisible(false);
        //btnElimiarGestion.setVisible(false);
        //btnEditarGestion.setVisible(false);
        panelAcciones.add(btnEditar);
        panelAcciones.add(btnEliminar);
        panelAcciones.add(btnAgregar);
        //panelAcciones.add(btnGestionar);
        //panelAcciones.add(btnEditarGestion);
        //panelAcciones.add(btnElimiarGestion);

        PanelUnidades panelUnidades = new PanelUnidades(this);
        panelUnidades.armarPanelEditar();
        panelUnidades.armarPanelMostrar();
        panelUnidades.armarPanelAgregar();
        panelUnidades.armarPanelEliminar();

        PanelAdministradora panelAdministradora = new PanelAdministradora(this);
        panelAdministradora.armarPanelAgregar();
        panelAdministradora.armarPanelEditar();
        panelAdministradora.armarPanelEliminar();

        PanelGestion panelGestion = new PanelGestion(this);
        panelGestion.armarPanelAgregarGestion();
        panelGestion.armarPanelEditarGestion();
        panelGestion.armarPanelEliminarGestion();

        //Creamos los componentes del formulario agregar
        JTextField txtNombre = new JTextField(10);
        JTextField txtDireccion = new JTextField(15);
        JTextField txtLocalidad = new JTextField(20);
        JTextField agregarCodigoPostal = new JTextField(20);
        JTextField agregarCantidadUnidades = new JTextField(20);
        JTextField agregarCantidadPisos = new JTextField(20);
        JTextField agregarLiquidacionExpensas = new JTextField(20);
        JTextField agregarFechaLiquidacionExpensas = new JTextField(20);

        //Creamos un contenedor (Panel) y organizar los componentes
        JPanel panelFormularioAgregar = new JPanel(new GridLayout(10, 10, 6, 6));
        panelFormularioAgregar.add(new JLabel("Nombre:"));
        panelFormularioAgregar.add(txtNombre);
        panelFormularioAgregar.add(new JLabel("Dirección:"));
        panelFormularioAgregar.add(txtDireccion);
        panelFormularioAgregar.add(new JLabel("Localidad:"));
        panelFormularioAgregar.add(txtLocalidad);
        panelFormularioAgregar.add(new JLabel("Codigo Postal:"));
        panelFormularioAgregar.add(agregarCodigoPostal);
        panelFormularioAgregar.add(new JLabel("Cantidad Unidades: "));
        panelFormularioAgregar.add(agregarCantidadUnidades);
        panelFormularioAgregar.add(new JLabel("Cantidad Pisos: "));
        panelFormularioAgregar.add(agregarCantidadPisos);
        panelFormularioAgregar.add(new JLabel("Liquidacion Expensas:"));
        panelFormularioAgregar.add(agregarLiquidacionExpensas);
        panelFormularioAgregar.add(new JLabel("Fecha Liquidacion Expensas:"));
        panelFormularioAgregar.add(agregarFechaLiquidacionExpensas);

        //Creamos los componentes del formulario editar
        JTextField idEdificioModificar = new JTextField(10);
        JTextField editarNombre = new JTextField(10);
        JTextField editarDireccion = new JTextField(10);
        JTextField editarLocalidad = new JTextField(10);
        JTextField editarCodigoPostal = new JTextField(10);
        JTextField editarCantidadUnidades = new JTextField(10);
        JTextField editarCantidadPisos = new JTextField(10);
        JTextField editarLiquidacionExpensas = new JTextField(10);
        JTextField editarFechaLiquidacionExpensas = new JTextField(10);

        JPanel panelFormularioEditar = new JPanel(new GridLayout(10, 15, 8, 8));
        //panelFormularioEditar.setLayout(null);
        panelFormularioEditar.setPreferredSize(new Dimension(400, 400));
        panelFormularioEditar.add(new JLabel("ID: "));
        panelFormularioEditar.add(idEdificioModificar);
        idEdificioModificar.setEditable(false);
        panelFormularioEditar.add(new JLabel("Nombre:"));
        panelFormularioEditar.add(editarNombre);
        panelFormularioEditar.add(new JLabel("Dirección:"));
        panelFormularioEditar.add(editarDireccion);
        panelFormularioEditar.add(new JLabel("Localidad:"));
        panelFormularioEditar.add(editarLocalidad);
        panelFormularioEditar.add(new JLabel("Codigo Postal:"));
        panelFormularioEditar.add(editarCodigoPostal);
        panelFormularioEditar.add(new JLabel("Cantidad Unidades: "));
        panelFormularioEditar.add(editarCantidadUnidades);
        panelFormularioEditar.add(new JLabel("Cantidad Pisos: "));
        panelFormularioEditar.add(editarCantidadPisos);
        panelFormularioEditar.add(new JLabel("Liquidacion Expensas:"));
        panelFormularioEditar.add(editarLiquidacionExpensas);
        panelFormularioEditar.add(new JLabel("Fecha Liquidacion Expensas:"));
        panelFormularioEditar.add(editarFechaLiquidacionExpensas);

        //Componentes formulario Eliminar
        JTextField idEdificioEliminar = new JTextField(10);
        JTextField nombreEliminar = new JTextField(10);
        JTextField direccionEliminar = new JTextField(10);
        JTextField localidadEliminar = new JTextField(10);
        JTextField codigoPostalEliminar = new JTextField(10);
        JTextField cantidadUnidadesEliminar = new JTextField(10);
        JTextField cantidadPisosEliminar = new JTextField(10);
        JTextField liquidacionExpensasEliminar = new JTextField(10);
        JTextField fechaLiquidacionExpensasEliminar = new JTextField(10);

        JPanel panelTituloEliminar = new JPanel(new BorderLayout());
        JLabel tituloEliminar = new JLabel("Eliminar edificio", SwingConstants.CENTER);
        tituloEliminar.setFont(tituloEliminar.getFont().deriveFont(Font.BOLD, 24f));
        panelTituloEliminar.add(tituloEliminar, BorderLayout.NORTH);

        JPanel panelFormularioEliminar = new JPanel(new GridLayout(10, 10,8,8));
        //panelFormularioEliminar.add(tituloEliminar);
        panelFormularioEliminar.add(new JLabel("ID: "));
        panelFormularioEliminar.add(idEdificioEliminar);
        panelFormularioEliminar.add(new JLabel("Nombre:"));
        panelFormularioEliminar.add(nombreEliminar);
        panelFormularioEliminar.add(new JLabel("Direccion:"));
        panelFormularioEliminar.add(direccionEliminar);
        panelFormularioEliminar.add(new JLabel("Localidad:"));
        panelFormularioEliminar.add(localidadEliminar);
        panelFormularioEliminar.add(new JLabel("Codigo Postal:"));
        panelFormularioEliminar.add(codigoPostalEliminar);
        panelFormularioEliminar.add(new JLabel("Cantidad Unidades:"));
        panelFormularioEliminar.add(cantidadUnidadesEliminar);
        panelFormularioEliminar.add(new JLabel("Cantidad Pisos:"));
        panelFormularioEliminar.add(cantidadPisosEliminar);
        panelFormularioEliminar.add(new JLabel("Liquidacion Expensas:"));
        panelFormularioEliminar.add(liquidacionExpensasEliminar);
        panelFormularioEliminar.add(new JLabel("Fecha Liquidacion Expensas:"));
        panelFormularioEliminar.add(fechaLiquidacionExpensasEliminar);

        panelTituloEliminar.add(panelFormularioEliminar, BorderLayout.CENTER);

        idEdificioEliminar.setEditable(false);
        nombreEliminar.setEditable(false);
        direccionEliminar.setEditable(false);
        localidadEliminar.setEditable(false);
        codigoPostalEliminar.setEditable(false);
        cantidadUnidadesEliminar.setEditable(false);
        cantidadPisosEliminar.setEditable(false);
        liquidacionExpensasEliminar.setEditable(false);
        fechaLiquidacionExpensasEliminar.setEditable(false);

        /*JPanel gestionarEdificio = new JPanel(new GridLayout(10, 10,8,8));
        JTextField idEdificioGestion = new JTextField(10);
        idEdificioGestion.setEditable(false);
        JTextField expensasOrdinarias = new JTextField(10);
        JTextField expensasExtraordinarias = new JTextField(10);
        JTextField sueldoEmpleado = new JTextField(10);
        JTextField gastosMantenimiento = new JTextField(10);
        JLabel balanceTotalLabel = new JLabel();

        gestionarEdificio.add(new JLabel("ID Edificio: "));
        gestionarEdificio.add(idEdificioGestion);
        gestionarEdificio.add(new JLabel("Expensas ordinarias (Entradas): "));
        gestionarEdificio.add(expensasOrdinarias);
        gestionarEdificio.add(new JLabel("Expensas Extraordinarias (Entradas): "));
        gestionarEdificio.add(expensasExtraordinarias);
        gestionarEdificio.add(new JLabel("Sueldo empleado (Salidas): "));
        gestionarEdificio.add(sueldoEmpleado);
        gestionarEdificio.add(new JLabel("Gastos mantenimiento (Salidas): "));
        gestionarEdificio.add(gastosMantenimiento);
        gestionarEdificio.add(balanceTotalLabel);

        //editar gestionar panel
        JPanel editarGestionPanel = new JPanel(new GridLayout(10, 10,8,8));
        JTextField idEdificioEditarGestion = new JTextField(10);
        idEdificioEditarGestion.setEditable(false);
        JTextField editarExpensasOrdinarias = new JTextField(10);
        JTextField editarExpensasExtraordinarias = new JTextField(10);
        JTextField editarSueldoEmpleado = new JTextField(10);
        JTextField editarGastosMantenimiento = new JTextField(10);

        editarGestionPanel.add(new JLabel("ID Edificio: "));
        editarGestionPanel.add(idEdificioEditarGestion);
        editarGestionPanel.add(new JLabel("Expensas ordinarias (Entradas): "));
        editarGestionPanel.add(editarExpensasOrdinarias);
        editarGestionPanel.add(new JLabel("Expensas Extraordinarias (Entradas): "));
        editarGestionPanel.add(editarExpensasExtraordinarias);
        editarGestionPanel.add(new JLabel("Sueldo empleado (Salidas): "));
        editarGestionPanel.add(editarSueldoEmpleado);
        editarGestionPanel.add(new JLabel("Gastos mantenimiento (Salidas): "));
        editarGestionPanel.add(editarGastosMantenimiento);


        //elimiar gestionar panel
        JPanel eliminarGestionPanel = new JPanel(new GridLayout(10, 10,8,8));
        JTextField idEdificioEliminarGestion = new JTextField(10);
        idEdificioEliminarGestion.setEditable(false);
        JTextField eliminarExpensasOrdinarias = new JTextField(10);
        JTextField eliminarExpensasExtraordinarias = new JTextField(10);
        JTextField eliminarSueldoEmpleado = new JTextField(10);
        JTextField eliminarGastosMantenimiento = new JTextField(10);

        eliminarGestionPanel.add(new JLabel("ID Edificio: "));
        eliminarGestionPanel.add(idEdificioEliminarGestion);
        eliminarGestionPanel.add(new JLabel("Expensas ordinarias (Entradas): "));
        eliminarGestionPanel.add(eliminarExpensasOrdinarias);
        eliminarGestionPanel.add(new JLabel("Expensas Extraordinarias (Entradas): "));
        eliminarGestionPanel.add(eliminarExpensasExtraordinarias);
        eliminarGestionPanel.add(new JLabel("Sueldo empleado (Salidas): "));
        eliminarGestionPanel.add(eliminarSueldoEmpleado);
        eliminarGestionPanel.add(new JLabel("Gastos mantenimiento (Salidas): "));
        eliminarGestionPanel.add(eliminarGastosMantenimiento);*/

        //selección de la tabla
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int filaSeleccionada = tabla.getSelectedRow();

            if(filaSeleccionada != -1){
                Object valorCelda = tabla.getValueAt(filaSeleccionada, 0);
                idSeleccionado = Integer.parseInt(valorCelda.toString());
                try{
                    edificio = serviceEdificio.consultarEdificio(idSeleccionado);
                    Gestion gestion = serviceGestion.consultarGestion(idSeleccionado);
                    edificio.setGestion(gestion);
                }catch(ServiceException d){
                    JOptionPane.showMessageDialog(
                            PanelEdificio.this,
                            "Error en mostrar el edificio actual" + d.getMessage()
                    );
                }
                System.out.println(idSeleccionado);
                //remover luego
                //System.out.println(idSeleccionado);
                if (!e.getValueIsAdjusting()) {
                    // Ocultar si no hay selección
                    btnEditar.setVisible(tabla.getSelectedRow() != -1); // Mostrar botón
                    btnEliminar.setVisible(tabla.getSelectedRow() != -1);
                    //btnGestionar.setVisible(tabla.getSelectedRow() != -1);
                    //btnEditarGestion.setVisible(tabla.getSelectedRow() != -1);
                    //btnElimiarGestion.setVisible(tabla.getSelectedRow() != -1);

                    panelUnidades.getBtnMostrarUnidades().setVisible(tabla.getSelectedRow() != -1);
                    panelUnidades.getBtnAgregarUnidades().setVisible(tabla.getSelectedRow() != -1);
                    panelUnidades.getBtnEditarUnidades().setVisible(tabla.getSelectedRow() != -1);
                    panelUnidades.getBtnEliminarUnidades().setVisible(tabla.getSelectedRow() != -1);
                    //panelUnidades.getBtnAgregarUnidades().setVisible(tabla.getSelectedRow() != -1);

                    panelGestion.getBtnGestionar().setVisible(tabla.getSelectedRow() != -1);
                    panelGestion.getBtnEditarGestion().setVisible(tabla.getSelectedRow() != -1);
                    panelGestion.getBtnElimiarGestion().setVisible(tabla.getSelectedRow() != -1);

                    // Revalidar y repintar el panel de acciones
                    panelAcciones.revalidate();
                    panelAcciones.repaint();

                    panelUnidades.setIdSeleccionado(idSeleccionado);
                    panelGestion.setIdSeleccionado(idSeleccionado);

                    panelUnidades.revalidate();
                    panelUnidades.repaint();

                    panelGestion.revalidate();
                    panelGestion.repaint();


                    try{
                        panelUnidades.actualizarPanelMostrarUnidades();
                    }catch(ServiceException d){
                        throw new RuntimeException(d);
                    }

                    panelGestion.getIdEdificioGestion().setText(String.valueOf(idSeleccionado));
                    panelGestion.getIdEdificioEditarGestion().setText(String.valueOf(idSeleccionado));
                    panelGestion.getIdEdificioEliminarGestion().setText(String.valueOf(idSeleccionado));

                    //idEdificioGestion.setText(String.valueOf(idSeleccionado));
                    //idEdificioEditarGestion.setText(String.valueOf(idSeleccionado));
                    //idEdificioEliminarGestion.setText(String.valueOf(idSeleccionado));


                    try{
                        Gestion gestion = serviceGestion.consultarGestion(idSeleccionado);

                        panelGestion.getEditarExpensasOrdinarias().setText(String.valueOf(gestion.getExpensasOrdinarias()));
                        panelGestion.getEditarExpensasExtraordinarias().setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                        panelGestion.getEditarSueldoEmpleado().setText(String.valueOf(gestion.getSueldoEmpleado()));
                        panelGestion.getEditarGastosMantenimiento().setText(String.valueOf(gestion.getGastosMantenimiento()));
                        panelGestion.getEntradasEdificio().setText("Entradas: " + String.valueOf(gestion.getEntradas()));
                        panelGestion.getSalidasEdificio().setText("Salidas: " + String.valueOf(gestion.getSalidas()));
                        panelGestion.getBalanceLiquidacionExpensas().setText("Balance Liquidacion Expensas: " + String.valueOf(gestion.getLiquidacionExpensas()));

                        panelGestion.getEliminarExpensasOrdinarias().setText(String.valueOf(gestion.getExpensasOrdinarias()));
                        panelGestion.getEliminarExpensasExtraordinarias().setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                        panelGestion.getEliminarSueldoEmpleado().setText(String.valueOf(gestion.getSueldoEmpleado()));
                        panelGestion.getEliminarGastosMantenimiento().setText(String.valueOf(gestion.getGastosMantenimiento()));
                    }catch (ServiceException d){
                        JOptionPane.showMessageDialog(
                                this,
                                "Generando entradas, salidas y balance... Espere." + d.getMessage()
                        );
                    }

                    //panelGestion.getEditarExpensasOrdinarias().setText(String.valueOf(edificio.getGestion().getExpensasOrdinarias()));
                    //panelGestion.getEditarExpensasExtraordinarias().setText(String.valueOf(edificio.getGestion().getExpensasExtraordinarias()));
                    //panelGestion.getEditarSueldoEmpleado().setText(String.valueOf(edificio.getGestion().getSueldoEmpleado()));
                    //panelGestion.getEditarGastosMantenimiento().setText(String.valueOf(edificio.getGestion().getGastosMantenimiento()));
                    //panelGestion.getEntradasEdificio().setText("Entradas: " + String.valueOf(edificio.getGestion().getEntradas()));
                    //panelGestion.getSalidasEdificio().setText("Salidas: " + String.valueOf(edificio.getGestion().getSalidas()));
                    //panelGestion.getBalanceLiquidacionExpensas().setText("Balance Liquidacion Expensas: " + String.valueOf(edificio.getGestion().getLiquidacionExpensas()));

                    //editarExpensasOrdinarias.setText(String.valueOf(edificio.getGestion().getExpensasOrdinarias()));
                    //editarExpensasExtraordinarias.setText(String.valueOf(edificio.getGestion().getExpensasExtraordinarias()));
                    //editarSueldoEmpleado.setText(String.valueOf(edificio.getGestion().getSueldoEmpleado()));
                    //editarGastosMantenimiento.setText(String.valueOf(edificio.getGestion().getGastosMantenimiento()));

                    /*try{
                        //int idEdificioEditarGestion = Integer.parseInt(idEdificioGestion.getText());
                        //Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));
                        editarExpensasOrdinarias.setText(String.valueOf(edificio.getGestion().getExpensasOrdinarias()));
                        editarExpensasExtraordinarias.setText(String.valueOf(edificio.getGestion().getExpensasExtraordinarias()));
                        editarSueldoEmpleado.setText(String.valueOf(edificio.getGestion().getSueldoEmpleado()));
                        editarGastosMantenimiento.setText(String.valueOf(edificio.getGestion().getGastosMantenimiento()));
                    }catch(ServiceException d) {
                        JOptionPane.showMessageDialog(
                                PanelEdificio.this,
                                "Error al consultar la gestion" + d.getMessage()
                        );
                    }*/

                    //panelGestion.getEliminarExpensasOrdinarias().setText(String.valueOf(edificio.getGestion().getExpensasOrdinarias()));
                    //panelGestion.getEliminarExpensasExtraordinarias().setText(String.valueOf(edificio.getGestion().getExpensasExtraordinarias()));
                    //panelGestion.getEliminarSueldoEmpleado().setText(String.valueOf(edificio.getGestion().getSueldoEmpleado()));
                    //panelGestion.getEliminarGastosMantenimiento().setText(String.valueOf(edificio.getGestion().getGastosMantenimiento()));

                    //eliminarExpensasOrdinarias.setText(String.valueOf(edificio.getGestion().getExpensasOrdinarias()));
                    //eliminarExpensasExtraordinarias.setText(String.valueOf(edificio.getGestion().getExpensasExtraordinarias()));
                    //eliminarSueldoEmpleado.setText(String.valueOf(edificio.getGestion().getSueldoEmpleado()));
                    //eliminarGastosMantenimiento.setText(String.valueOf(edificio.getGestion().getGastosMantenimiento()));

                    /*try{
                        //int idEdificioEditarGestion = Integer.parseInt(idEdificioGestion.getText());
                        //Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));
                        eliminarExpensasOrdinarias.setText(String.valueOf(edificio.getGestion().getExpensasOrdinarias()));
                        eliminarExpensasExtraordinarias.setText(String.valueOf(edificio.getGestion().getExpensasExtraordinarias()));
                        eliminarSueldoEmpleado.setText(String.valueOf(edificio.getGestion().getSueldoEmpleado()));
                        eliminarGastosMantenimiento.setText(String.valueOf(edificio.getGestion().getGastosMantenimiento()));
                    }catch(ServiceException d) {
                        JOptionPane.showMessageDialog(
                                PanelEdificio.this,
                                "Error al consultar la gestion" + d.getMessage()
                        );
                    }*/

                    //panelUnidades.actualizarPanelMostrarUnidades();
                }
            }

        });

        panelUnidades.setIdSeleccionado(idSeleccionado);

        panelUnidades.actionBtnAgregarUnidad(idSeleccionado);
        panelUnidades.actionBtnMostrarUnidades(idSeleccionado);
        panelUnidades.actionBtnEditarUnidades(idSeleccionado);
        panelUnidades.actionBtnEliminarUnidad();
        panelUnidades.actionBtnBuscarUnidadEditar();
        panelUnidades.actionBtnBuscarUnidadEliminar();

        panelAdministradora.actionBtnAgregarAdministradora();
        panelAdministradora.actionBtnEditarAdministradora();
        panelAdministradora.actionBtnEliminarAdministradora();

        panelGestion.actionBtnGestionar(edificio);
        panelGestion.actionBtnEditarGestion(edificio);
        panelGestion.actionBtnEliminarGestion(edificio);

        /*btnEditarGestion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int opcion = JOptionPane.showConfirmDialog(
                        PanelEdificio.this,
                        liquidarExpensasPanel,
                        "Liquidacion total de expensas",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );
                //traer todas las unidades del edificio.
                //sumar el porcentaje, ubicacion y ambientes para el calculo de expensas.
                //sumar todas las liquidaciones y mostrar las liquidaciones por unidad.
                liquidarExpensasPanel.removeAll();
                try{
                    ArrayList<Unidad> unidades = new ArrayList<>();
                    ServiceUnidad serviceUnidad = new ServiceUnidad();
                    serviceUnidad.calcularExpensasPorUnidad(idSeleccionado);
                    unidades = serviceUnidad.consultarTodoPorID(idSeleccionado);
                    int expensas = 0;
                    JLabel[] labelsUnidades = new JLabel[unidades.size()];
                    for (int i = 0; i < unidades.size(); i++){
                        expensas += unidades.get(i).getExpensas();

                        labelsUnidades[i] = new JLabel("Unidad " + (i + 1) + " - Expensas: " + unidades.get(i).getExpensas());

                        liquidarExpensasPanel.add(labelsUnidades[i]);
                    }
                    liquidacionTotal.setText("Liquidacion total del edificio: " + String.valueOf(expensas));
                    liquidarExpensasPanel.add(liquidacionTotal);
                    liquidarExpensasPanel.revalidate();
                    liquidarExpensasPanel.repaint();
                    //mover a service
                }catch(ServiceException d){
                    JOptionPane.showMessageDialog(
                            PanelEdificio.this,
                            "Error al obtener todas las unidades!" + d.getMessage()
                    );
                }

                //liquidacionTotal.setText("liquidacion");
            }
        });*/

        /*btnGestionar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int opcion = JOptionPane.showConfirmDialog(
                        PanelEdificio.this,
                        gestionarEdificio,
                        "Gestion del Edificio",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

                if(opcion == JOptionPane.OK_OPTION) {
                    int idEdificioAgregarGestion = Integer.parseInt(idEdificioGestion.getText());
                    float expensasOrdinariasAgregarGestion = Float.parseFloat(expensasOrdinarias.getText());
                    float expensasExtraordinariasAgregarGestion = Float.parseFloat(expensasExtraordinarias.getText());
                    float sueldoEmpleadoAgregarGestion = Float.parseFloat(sueldoEmpleado.getText());
                    float gastosMantenimientoAgregarGestion = Float.parseFloat(gastosMantenimiento.getText());

                    Object[] data = new Object[5];
                    data[0] = idEdificioAgregarGestion;
                    data[1] = expensasOrdinariasAgregarGestion;
                    data[2] = expensasExtraordinariasAgregarGestion;
                    data[3] = sueldoEmpleadoAgregarGestion;
                    data[4] = gastosMantenimientoAgregarGestion;

                    Gestion gestionAgregar = new Gestion();
                    gestionAgregar.setIdEdificio((Integer)data[0]);
                    gestionAgregar.setExpensasOrdinarias((Float)data[1]);
                    gestionAgregar.setExpensasExtraordinarias((Float)data[2]);
                    gestionAgregar.setSueldoEmpleado((Float)data[3]);
                    gestionAgregar.setGastosMantenimiento((Float)data[4]);

                    try {
                        serviceGestion.agregarGestion(data);
                        edificio.setGestion(gestionAgregar);
                        JOptionPane.showMessageDialog(
                                PanelEdificio.this,
                                "Gestion agregada con exito!"
                        );
                    } catch (ServiceException d) {
                        JOptionPane.showMessageDialog(
                                PanelEdificio.this,
                                "Error al agregar la gestion" + d.getMessage()
                        );
                    }

                    Gestion gestion = edificio.getGestion();
                    //Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));
                    editarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                    editarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                    editarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                    editarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));

                    eliminarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                    eliminarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                    eliminarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                    eliminarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));
                }

                //int idEdificioEditarGestion = Integer.parseInt(idEdificioGestion.getText());
                /*Gestion gestion = edificio.getGestion();
                //Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));
                editarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                editarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                editarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                editarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));*/

                /*try{
                    //int idEdificioEditarGestion = Integer.parseInt(idEdificioGestion.getText());
                    Gestion gestion = edificio.getGestion();
                    //Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));
                    editarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                    editarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                    editarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                    editarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));
                }catch(ServiceException d) {
                    JOptionPane.showMessageDialog(
                            PanelEdificio.this,
                            "Error al consultar la gestion" + d.getMessage()
                    );
                }*/

                /*eliminarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                eliminarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                eliminarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                eliminarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));*/

                /*try{
                    //int idEdificioEditarGestion = Integer.parseInt(idEdificioGestion.getText());
                    Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));
                    eliminarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                    eliminarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                    eliminarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                    eliminarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));
                }catch(ServiceException d) {
                    JOptionPane.showMessageDialog(
                            PanelEdificio.this,
                            "Error al consultar la gestion" + d.getMessage()
                    );
                }

            }
        });*/

        /*btnEditarGestion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int opcion = JOptionPane.showConfirmDialog(
                        PanelEdificio.this,
                        editarGestionPanel,
                        "Editar Gestion del Edificio",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

                //Gestion gestion = edificio.getGestion();
                //System.out.println("edificio actual: " + edificio.getId());
                //Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));

                /*editarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                editarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                editarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                editarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));*/

                /*try{
                    //edificio = serviceEdificio.consultarEdificio(idSeleccionado);
                    Gestion gestion = edificio.getGestion();
                    System.out.println("edificio actual: " + edificio.getId());
                    //Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));

                    editarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                    editarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                    editarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                    editarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));

                    eliminarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                    eliminarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                    eliminarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                    eliminarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));
                }catch(ServiceException d){
                    JOptionPane.showMessageDialog(
                            PanelEdificio.this,
                            "Error en mostrar el edificio actual" + d.getMessage()
                    );
                }*/

                /*try{
                    //int idEdificioEditarGestion = Integer.parseInt(idEdificioGestion.getText());
                    Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));
                    editarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                    editarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                    editarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                    editarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));
                }catch(ServiceException d) {
                    JOptionPane.showMessageDialog(
                            PanelEdificio.this,
                            "Error al consultar la gestion" + d.getMessage()
                    );
                }*/

                /*if(opcion == JOptionPane.OK_OPTION){
                    int idEdificioGestionEditar = Integer.parseInt(idEdificioEditarGestion.getText());
                    float expensasOrdinariasEditarGestion = Float.parseFloat(editarExpensasOrdinarias.getText());
                    float expensasExtraOrdinariasEditarGestion = Float.parseFloat(editarExpensasExtraordinarias.getText());
                    float sueldoEmpleadoEditarGestion = Float.parseFloat(editarSueldoEmpleado.getText());
                    float gastosMantenimientoEditarGestion = Float.parseFloat(editarGastosMantenimiento.getText());
                    //System.out.println("gastosMantenimientoEditarGestion" + gastosMantenimientoEditarGestion);

                    Object[] data = new Object[5];
                    data[0] = idEdificioGestionEditar;
                    data[1] = expensasOrdinariasEditarGestion;
                    data[2] = expensasExtraOrdinariasEditarGestion;
                    data[3] = sueldoEmpleadoEditarGestion;
                    data[4] = gastosMantenimientoEditarGestion;

                    try {
                        serviceGestion.modificarGestion(data);
                        JOptionPane.showMessageDialog(
                                PanelEdificio.this,
                                "Gestion editada con exito!"
                        );
                    } catch (ServiceException d) {
                        JOptionPane.showMessageDialog(
                                PanelEdificio.this,
                                "Error al editar la gestion" + d.getMessage()
                        );
                    }

                }

                try{
                    Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));
                    eliminarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                    eliminarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                    eliminarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                    eliminarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));

                }catch(ServiceException d){
                    JOptionPane.showMessageDialog(
                            PanelEdificio.this,
                            "Error en volver a consultar la gestion" + d.getMessage()
                    );
                }*/

                //edificio = serviceEdificio.consultarEdificio(idSeleccionado);

                /*try{
                    //int idEdificioEditarGestion = Integer.parseInt(idEdificioGestion.getText());
                    Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));
                    eliminarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                    eliminarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                    eliminarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                    eliminarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));
                }catch(ServiceException d) {
                    JOptionPane.showMessageDialog(
                            PanelEdificio.this,
                            "Error al consultar la gestion" + d.getMessage()
                    );
                }
            }
        });*/

        /*btnElimiarGestion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int opcion = JOptionPane.showConfirmDialog(
                        PanelEdificio.this,
                        eliminarGestionPanel,
                        "Eliminar Gestion del Edificio",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

                if(opcion == JOptionPane.OK_OPTION){
                    try {
                        serviceGestion.eliminar(idSeleccionado);
                        JOptionPane.showMessageDialog(
                                PanelEdificio.this,
                                "Gestion eliminada con exito!"
                        );
                    } catch (ServiceException d) {
                        JOptionPane.showMessageDialog(
                                PanelEdificio.this,
                                "Error al eliminar la gestion" + d.getMessage()
                        );
                    }
                }

                Gestion gestion = new Gestion();
                gestion.setIdEdificio(edificio.getId());
                gestion.setExpensasOrdinarias(edificio.getGestion().getExpensasOrdinarias());
                gestion.setExpensasExtraordinarias(edificio.getGestion().getExpensasExtraordinarias());
                gestion.setSueldoEmpleado(edificio.getGestion().getSueldoEmpleado());
                gestion.setGastosMantenimiento(edificio.getGestion().getGastosMantenimiento());
                System.out.println("edificio actual: " + edificio.getId());
                System.out.println("gestion actual: " + gestion.getExpensasExtraordinarias() + " " + gestion.getExpensasExtraordinarias() + " " + gestion.getSueldoEmpleado() + " " + gestion.getGastosMantenimiento());


                try{
                    gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));
                    editarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                    editarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                    editarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                    editarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));

                    eliminarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                    eliminarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                    eliminarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                    eliminarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));

                }catch(ServiceException d){
                    JOptionPane.showMessageDialog(
                            PanelEdificio.this,
                            "Error en volver a consultar la gestion" + d.getMessage()
                    );
                }

                //Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));

                /*try{
                    //edificio = serviceEdificio.consultarEdificio(idSeleccionado);
                    Gestion gestion = new Gestion();
                    gestion.setIdEdificio(edificio.getId());
                    gestion.setExpensasOrdinarias(edificio.getGestion().getExpensasOrdinarias());
                    gestion.setExpensasExtraordinarias(edificio.getGestion().getExpensasExtraordinarias());
                    gestion.setSueldoEmpleado(edificio.getGestion().getSueldoEmpleado());
                    gestion.setGastosMantenimiento(edificio.getGestion().getGastosMantenimiento());
                    System.out.println("edificio actual: " + edificio.getId());
                    System.out.println("gestion actual: " + gestion.getExpensasExtraordinarias() + " " + gestion.getExpensasExtraordinarias() + " " + gestion.getSueldoEmpleado() + " " + gestion.getGastosMantenimiento());


                    //Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));
                    editarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                    editarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                    editarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                    editarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));

                    eliminarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                    eliminarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                    eliminarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                    eliminarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));
                }catch(ServiceException d){
                    JOptionPane.showMessageDialog(
                            PanelEdificio.this,
                            "Error en mostrar el edificio actual" + d.getMessage()
                    );
                }*/


                /*try{
                    //int idEdificioEditarGestion = Integer.parseInt(idEdificioGestion.getText());
                    Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));
                    editarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                    editarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                    editarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                    editarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));
                }catch(ServiceException d) {
                    JOptionPane.showMessageDialog(
                            PanelEdificio.this,
                            "Error al consultar la gestion" + d.getMessage()
                    );
                }

                try{
                    //int idEdificioEditarGestion = Integer.parseInt(idEdificioGestion.getText());
                    Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));
                    eliminarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                    eliminarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                    eliminarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                    eliminarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));
                }catch(ServiceException d) {
                    JOptionPane.showMessageDialog(
                            PanelEdificio.this,
                            "Error al consultar la gestion" + d.getMessage()
                    );
                }
            }
        });*/

        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                int opcion = JOptionPane.showConfirmDialog(
                        PanelEdificio.this,
                        panelFormularioAgregar,
                        "Agregar Nuevo Edificio",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

                if(opcion == JOptionPane.OK_OPTION) {
                    String nuevoNombre = txtNombre.getText();
                    String nuevaDireccion = txtDireccion.getText();
                    String nuevaLocalidad = txtLocalidad.getText();
                    int nuevoCodigoPostal = Integer.parseInt(agregarCodigoPostal.getText());
                    int nuevoCantidadUnidades = Integer.parseInt(agregarCantidadUnidades.getText());
                    int nuevoCantidadPisos = Integer.parseInt(agregarCantidadPisos.getText());
                    int nuevoLiquidacionExpensas = Integer.parseInt(agregarLiquidacionExpensas.getText());
                    String nuevoFechaLiquidacionExpensas = agregarFechaLiquidacionExpensas.getText();

                    Object[] data = new Object[9];
                    data[0] = nuevoNombre;
                    data[1] = nuevaDireccion;
                    data[2] = nuevaLocalidad;
                    data[3] = nuevoCodigoPostal;
                    data[4] = nuevoCantidadUnidades;
                    data[5] = nuevoCantidadPisos;
                    data[6] = nuevoLiquidacionExpensas;
                    data[7] = nuevoFechaLiquidacionExpensas;
                    try {
                        serviceEdificio.agregarEdificio(data);
                        JOptionPane.showMessageDialog(
                                PanelEdificio.this,
                                "Edificio agregado con exito!"
                        );
                        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
                        modelo.setRowCount(0); //limpia la tabla

                        ArrayList<Edificio> lista = serviceEdificio.consultarTodo();

                        for (Edificio ed : lista) {
                            modelo.addRow(new Object[]{ed.getId(), ed.getNombre(), ed.getDireccion()});
                        }
                    } catch (ServiceException d) {
                        JOptionPane.showMessageDialog(
                                PanelEdificio.this,
                                "Error al agregar edificio" + d.getMessage()
                        );
                    }
                    //Mandar datos al ServiceEdificio para agregar un edificio.
                }
            }
        });

        btnEditar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                //service buscar en DB por id
                Edificio edificioConsultado = new Edificio();
                try {
                    edificioConsultado = serviceEdificio.consultarEdificio(idSeleccionado);
                    idEdificioModificar.setText(String.valueOf(edificioConsultado.getId()));
                    editarNombre.setText(edificioConsultado.getNombre());
                    editarDireccion.setText(edificioConsultado.getDireccion());
                    editarLocalidad.setText(edificioConsultado.getLocalidad());
                    editarCodigoPostal.setText(String.valueOf(edificioConsultado.getCodigoPostal()));
                    editarCantidadUnidades.setText(String.valueOf(edificioConsultado.getCantidadUnidades()));
                    editarCantidadPisos.setText(String.valueOf(edificioConsultado.getCantidadPisos()));
                    editarLiquidacionExpensas.setText(String.valueOf(edificioConsultado.getLiquidacionExpensas()));
                    editarFechaLiquidacionExpensas.setText(edificioConsultado.getFechaLiquidacionExpensas());
                } catch (ServiceException d) {
                    JOptionPane.showMessageDialog(
                            PanelEdificio.this,
                            "Error al consultar edificio" + d.getMessage()
                    );
                }

                int opcion = JOptionPane.showConfirmDialog(
                        PanelEdificio.this,
                        panelFormularioEditar,
                        "Editar Edificio",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

                if (opcion == JOptionPane.OK_OPTION) {
                    int idEdificio = Integer.parseInt(idEdificioModificar.getText());
                    String nuevoNombre = editarNombre.getText();
                    String nuevoDireccion = editarDireccion.getText();
                    String nuevoLocalidad = editarLocalidad.getText();
                    int nuevoCodigoPostal = Integer.parseInt(editarCodigoPostal.getText());
                    int nuevoCantidadUnidades = Integer.parseInt(editarCantidadUnidades.getText());
                    int nuevoCantidadPisos = Integer.parseInt(editarCantidadPisos.getText());
                    int nuevoLiquidacionExpensas = Integer.parseInt(editarLiquidacionExpensas.getText());
                    String nuevoFechaLiquidacionExpensas = editarFechaLiquidacionExpensas.getText();

                    Object[] data = new Object[9];
                    data[0] = nuevoNombre;
                    data[1] = nuevoDireccion;
                    data[2] = nuevoLocalidad;
                    data[3] = nuevoCodigoPostal;
                    data[4] = nuevoCantidadUnidades;
                    data[5] = nuevoCantidadPisos;
                    data[6] = nuevoLiquidacionExpensas;
                    data[7] = nuevoFechaLiquidacionExpensas;
                    data[8] = idEdificio;

                    try {
                        serviceEdificio.modificarEdificio(data);
                        JOptionPane.showMessageDialog(
                                PanelEdificio.this,
                                "Edificio modificado con exito!"
                        );
                        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
                        modelo.setRowCount(0); //limpia la tabla

                        ArrayList<Edificio> lista = serviceEdificio.consultarTodo();

                        for (Edificio ed : lista) {
                            modelo.addRow(new Object[]{ed.getId(), ed.getNombre(), ed.getDireccion()});
                        }
                    } catch (ServiceException d) {
                        JOptionPane.showMessageDialog(
                                PanelEdificio.this,
                                "Error al modificar edificio" + d.getMessage()
                        );
                    }
                }
            }
        });

        btnEliminar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                //llenar con los datos
                Edificio edificioConsultado = new Edificio();
                try{
                    edificioConsultado = serviceEdificio.consultarEdificio(idSeleccionado);
                    idEdificioEliminar.setText(String.valueOf(edificioConsultado.getId()));
                    nombreEliminar.setText(edificioConsultado.getNombre());
                    direccionEliminar.setText(edificioConsultado.getDireccion());
                    localidadEliminar.setText(edificioConsultado.getLocalidad());
                    codigoPostalEliminar.setText(String.valueOf(edificioConsultado.getCodigoPostal()));
                    cantidadUnidadesEliminar.setText(String.valueOf(edificioConsultado.getCantidadUnidades()));
                    cantidadPisosEliminar.setText(String.valueOf(edificioConsultado.getCantidadPisos()));
                    liquidacionExpensasEliminar.setText(String.valueOf(edificioConsultado.getLiquidacionExpensas()));
                    fechaLiquidacionExpensasEliminar.setText(edificioConsultado.getFechaLiquidacionExpensas());
                } catch (ServiceException d) {
                    JOptionPane.showMessageDialog(
                            PanelEdificio.this,
                            "Error al eliminar edificio" + d.getMessage()
                    );
                }
                int opcion = JOptionPane.showConfirmDialog(
                        PanelEdificio.this,
                        panelTituloEliminar,
                        "Eliminar Edificio",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

                if (opcion == JOptionPane.OK_OPTION){
                    try{
                        serviceEdificio.eliminar(idSeleccionado);
                        JOptionPane.showMessageDialog(
                                PanelEdificio.this,
                                "Edificio eliminado con exito!"
                        );
                        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
                        modelo.setRowCount(0); //limpia la tabla

                        ArrayList<Edificio> lista = serviceEdificio.consultarTodo();

                        for (Edificio ed : lista) {
                            modelo.addRow(new Object[]{ed.getId(), ed.getNombre(), ed.getDireccion()});
                        }
                    }catch(ServiceException d){
                        JOptionPane.showMessageDialog(
                                PanelEdificio.this,
                                "Error al eliminar edificio" + d.getMessage()
                        );
                    }
                }
            }
        });

        JPanel panelSur = new JPanel();
        panelSur.add(panelAcciones);
        panelSur.add(panelGestion);

        //Agregar los componentes directamente
        add(scrollPane, BorderLayout.CENTER);
        add(panelSur, BorderLayout.SOUTH);
        add(panelAdministradora, BorderLayout.NORTH);
        add(panelUnidades, BorderLayout.WEST);
        //add(panelGestion, BorderLayout.SOUTH);
    }

    public void recargarDatosTabla(ServiceEdificio serviceEdificio, JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0); //limpia la tabla

        ArrayList<Edificio> lista;

        try{
            lista = serviceEdificio.consultarTodo();

            for (Edificio ed : lista) {
                modelo.addRow(new Object[]{ed.getId(), ed.getNombre(), ed.getDireccion()});
            }
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(
                    PanelEdificio.this,
                    "Error al listar todos los edificios" + e.getMessage()
            );
        }
    }
    /*public void recargarDatosTabla() {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0); //limpia la tabla

        ArrayList<Edificio> lista;

        try{
            lista = this.serviceEdificio.consultarTodo();

            for (Edificio ed : lista) {
                modelo.addRow(new Object[]{ed.getId(), ed.getNombre(), ed.getDireccion()});
            }
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(
                    PanelEdificio.this,
                    "Error al listar todos los edificios" + e.getMessage()
            );
        }
    }*/
}
