package gui;

import entidades.Edificio;
import entidades.Gestion;
import org.h2.util.json.JSONValidationTargetWithoutUniqueKeys;
import service.ServiceException;
import service.ServiceGestion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PanelGestion extends JPanel {
    private PanelEdificio panelEdificio;

    private ServiceGestion serviceGestion;

    private JButton btnGestionar;
    private JButton btnEditarGestion;
    private JButton btnElimiarGestion;

    private JPanel gestionarEdificio;

    private JTextField idEdificioGestion = new JTextField(10);
    private JTextField expensasOrdinarias = new JTextField(10);
    private JTextField expensasExtraordinarias = new JTextField(10);
    private JTextField sueldoEmpleado = new JTextField(10);
    private JTextField gastosMantenimiento = new JTextField(10);

    private JPanel editarGestionPanel;

    private JTextField idEdificioEditarGestion = new JTextField(10);

    private JTextField editarExpensasOrdinarias = new JTextField(10);
    private JTextField editarExpensasExtraordinarias = new JTextField(10);
    private JTextField editarSueldoEmpleado = new JTextField(10);
    private JTextField editarGastosMantenimiento = new JTextField(10);

    private JLabel entradasEdificio = new JLabel("Entradas: ");
    private JLabel salidasEdificio = new JLabel("Salidas: ");
    private JLabel balanceLiquidacionExpensas = new JLabel("Balance Liquidacion Expensas: ");

    private JPanel eliminarGestionPanel;

    private JTextField idEdificioEliminarGestion = new JTextField(10);
    private JTextField eliminarExpensasOrdinarias = new JTextField(10);
    private JTextField eliminarExpensasExtraordinarias = new JTextField(10);
    private JTextField eliminarSueldoEmpleado = new JTextField(10);

    private JTextField eliminarGastosMantenimiento = new JTextField(10);

    public void setIdSeleccionado(int idSeleccionado) {
        this.idSeleccionado = idSeleccionado;
    }

    public int getIdSeleccionado() {
        return idSeleccionado;
    }

    private int idSeleccionado = 0;

    public PanelGestion(PanelEdificio panelEdificio){
        this.panelEdificio = panelEdificio;

        serviceGestion = new ServiceGestion();

        JPanel panelBotones = new JPanel();
        btnGestionar = new JButton("Agregar Gestion");
        btnEditarGestion = new JButton("Editar Gestion");
        btnElimiarGestion = new JButton("Eliminar Gestion");

        btnGestionar.setVisible(false);
        btnEditarGestion.setVisible(false);
        btnElimiarGestion.setVisible(false);

        //setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        add(btnGestionar);
        //add(Box.createHorizontalStrut(10));
        add(btnEditarGestion);
        //add(Box.createHorizontalStrut(10));
        add(btnElimiarGestion);

        //add(panelBotones);

        //add(btnGestionar);
        //add(btnEditarGestion);
        //add(btnElimiarGestion);
    }

    public JButton getBtnGestionar() {
        return btnGestionar;
    }

    public JButton getBtnEditarGestion() {
        return btnEditarGestion;
    }

    public JButton getBtnElimiarGestion() {
        return btnElimiarGestion;
    }

    public JTextField getIdEdificioGestion() {
        return idEdificioGestion;
    }

    public JTextField getIdEdificioEditarGestion() {
        return idEdificioEditarGestion;
    }

    public JTextField getIdEdificioEliminarGestion() {
        return idEdificioEliminarGestion;
    }

    public JTextField getEditarExpensasOrdinarias() {
        return editarExpensasOrdinarias;
    }

    public JTextField getEditarExpensasExtraordinarias() {
        return editarExpensasExtraordinarias;
    }

    public JTextField getEditarSueldoEmpleado() {
        return editarSueldoEmpleado;
    }

    public JTextField getEditarGastosMantenimiento() {
        return editarGastosMantenimiento;
    }

    public JTextField getEliminarExpensasOrdinarias() {
        return eliminarExpensasOrdinarias;
    }

    public JTextField getEliminarExpensasExtraordinarias() {
        return eliminarExpensasExtraordinarias;
    }

    public JTextField getEliminarSueldoEmpleado() {
        return eliminarSueldoEmpleado;
    }

    public JTextField getEliminarGastosMantenimiento() {
        return eliminarGastosMantenimiento;
    }

    public JLabel getEntradasEdificio() {
        return entradasEdificio;
    }

    public JLabel getSalidasEdificio() {
        return salidasEdificio;
    }

    public JLabel getBalanceLiquidacionExpensas() {
        return balanceLiquidacionExpensas;
    }

    public void armarPanelAgregarGestion(){
        gestionarEdificio = new JPanel(new GridLayout(10, 10,8,8));
        //JTextField idEdificioGestion = new JTextField(10);
        idEdificioGestion.setEditable(false);
        //JTextField expensasOrdinarias = new JTextField(10);
        //JTextField expensasExtraordinarias = new JTextField(10);
        //JTextField sueldoEmpleado = new JTextField(10);
        //JTextField gastosMantenimiento = new JTextField(10);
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
    }

    public void armarPanelEditarGestion(){
        //editar gestionar panel
        editarGestionPanel = new JPanel(new GridLayout(0, 1,0,10));
        idEdificioEditarGestion.setEditable(false);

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
        editarGestionPanel.add(entradasEdificio);
        editarGestionPanel.add(salidasEdificio);
        editarGestionPanel.add(balanceLiquidacionExpensas);
    }

    public void armarPanelEliminarGestion(){
        //elimiar gestionar panel
        eliminarGestionPanel = new JPanel(new GridLayout(10, 10,8,8));
        idEdificioEliminarGestion.setEditable(false);
        eliminarExpensasOrdinarias.setEditable(false);
        eliminarExpensasExtraordinarias.setEditable(false);
        eliminarSueldoEmpleado.setEditable(false);
        eliminarGastosMantenimiento.setEditable(false);

        eliminarGestionPanel.add(new JLabel("ID Edificio: "));
        eliminarGestionPanel.add(idEdificioEliminarGestion);
        eliminarGestionPanel.add(new JLabel("Expensas ordinarias (Entradas): "));
        eliminarGestionPanel.add(eliminarExpensasOrdinarias);
        eliminarGestionPanel.add(new JLabel("Expensas Extraordinarias (Entradas): "));
        eliminarGestionPanel.add(eliminarExpensasExtraordinarias);
        eliminarGestionPanel.add(new JLabel("Sueldo empleado (Salidas): "));
        eliminarGestionPanel.add(eliminarSueldoEmpleado);
        eliminarGestionPanel.add(new JLabel("Gastos mantenimiento (Salidas): "));
        eliminarGestionPanel.add(eliminarGastosMantenimiento);
    }

    public void actionBtnGestionar(Edificio edificio){
        btnGestionar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                int opcion = JOptionPane.showConfirmDialog(
                        panelEdificio,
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
                                panelEdificio,
                                "Gestion agregada con exito!"
                        );
                    } catch (ServiceException d) {
                        JOptionPane.showMessageDialog(
                                panelEdificio,
                                "Error al agregar la gestion" + d.getMessage()
                        );
                    }

                    try{
                        Gestion gestion = serviceGestion.consultarGestion(idSeleccionado);

                        editarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                        editarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                        editarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                        editarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));
                        entradasEdificio.setText("Entradas: " + String.valueOf(gestion.getEntradas()));
                        salidasEdificio.setText("Salidas: " + String.valueOf(gestion.getSalidas()));
                        balanceLiquidacionExpensas.setText("Balance Liquidacion Expensas: " + String.valueOf(gestion.getLiquidacionExpensas()));

                        eliminarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                        eliminarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                        eliminarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                        eliminarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));
                    }catch (ServiceException d){
                        JOptionPane.showMessageDialog(
                                panelEdificio,
                                "Generando entradas, salidas y balance... Espere." + d.getMessage()
                        );
                    }
                    //Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));
                }
            }
        });
    }

    public void actionBtnEditarGestion(Edificio edificio){
        btnEditarGestion.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                int opcion = JOptionPane.showConfirmDialog(
                        panelEdificio,
                        editarGestionPanel,
                        "Editar Gestion del Edificio",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

                if(opcion == JOptionPane.OK_OPTION){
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
                                panelEdificio,
                                "Gestion editada con exito!"
                        );
                    } catch (ServiceException d) {
                        JOptionPane.showMessageDialog(
                                panelEdificio,
                                "Error al editar la gestion" + d.getMessage()
                        );
                    }

                    try{
                        Gestion gestion = serviceGestion.consultarGestion(Integer.parseInt(idEdificioEditarGestion.getText()));
                        eliminarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                        eliminarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                        eliminarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                        eliminarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));

                        entradasEdificio.setText("Entradas: " + String.valueOf(gestion.getEntradas()));
                        salidasEdificio.setText("Salidas: " + String.valueOf(gestion.getSalidas()));
                        balanceLiquidacionExpensas.setText("Balance Liquidacion Expensas: " + String.valueOf(gestion.getLiquidacionExpensas()));

                    }catch(ServiceException d){
                        JOptionPane.showMessageDialog(
                                panelEdificio,
                                "Error en volver a consultar la gestion" + d.getMessage()
                        );
                    }

                }
            }
        });
    }

    public void actionBtnEliminarGestion(Edificio edificio){
        btnElimiarGestion.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                int opcion = JOptionPane.showConfirmDialog(
                        panelEdificio,
                        eliminarGestionPanel,
                        "Eliminar Gestion del Edificio",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

                if(opcion == JOptionPane.OK_OPTION){
                    try {
                        serviceGestion.eliminar(idSeleccionado);
                        JOptionPane.showMessageDialog(
                                panelEdificio,
                                "Gestion eliminada con exito!"
                        );
                    } catch (ServiceException d) {
                        JOptionPane.showMessageDialog(
                                panelEdificio,
                                "Error al eliminar la gestion" + d.getMessage()
                        );
                    }

                    Gestion gestion = new Gestion();
                    gestion.setIdEdificio(edificio.getId());
                    gestion.setExpensasOrdinarias(edificio.getGestion().getExpensasOrdinarias());
                    gestion.setExpensasExtraordinarias(edificio.getGestion().getExpensasExtraordinarias());
                    gestion.setSueldoEmpleado(edificio.getGestion().getSueldoEmpleado());
                    gestion.setGastosMantenimiento(edificio.getGestion().getGastosMantenimiento());

                    try{
                        gestion = serviceGestion.consultarGestion(idSeleccionado);
                        editarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                        editarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                        editarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                        editarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));
                        entradasEdificio.setText("Entradas: " + String.valueOf(gestion.getEntradas()));
                        salidasEdificio.setText("Salidas: " + String.valueOf(gestion.getSalidas()));
                        balanceLiquidacionExpensas.setText("Balance Liquidacion Expensas: " + String.valueOf(gestion.getLiquidacionExpensas()));

                        eliminarExpensasOrdinarias.setText(String.valueOf(gestion.getExpensasOrdinarias()));
                        eliminarExpensasExtraordinarias.setText(String.valueOf(gestion.getExpensasExtraordinarias()));
                        eliminarSueldoEmpleado.setText(String.valueOf(gestion.getSueldoEmpleado()));
                        eliminarGastosMantenimiento.setText(String.valueOf(gestion.getGastosMantenimiento()));

                    }catch(ServiceException d){
                        JOptionPane.showMessageDialog(
                                panelEdificio,
                                "Error en volver a consultar la gestion" + d.getMessage()
                        );
                    }
                }

                //System.out.println("edificio actual: " + edificio.getId());
                //System.out.println("gestion actual: " + gestion.getExpensasExtraordinarias() + " " + gestion.getExpensasExtraordinarias() + " " + gestion.getSueldoEmpleado() + " " + gestion.getGastosMantenimiento());

            }
        });
    }

}
