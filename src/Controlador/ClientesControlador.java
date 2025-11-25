/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;


import Modelo.Clientes;
import Modelo.ClientesDAO;
import Util.Validaciones;
import Vista.VistaClientes;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author CristianTv
 */
public class ClientesControlador implements ActionListener {
    
    VistaClientes vista = new VistaClientes();
    Clientes p = new Clientes();
    ClientesDAO control = new ClientesDAO();
    DefaultTableModel modelo = new DefaultTableModel();
    
    public ClientesControlador (VistaClientes v){
        this.vista=v;
        this.vista.btnLISTAR.addActionListener(this);
        this.vista.btnGUARDAR.addActionListener(this);
        //PARA EL EDITAR
        this.vista.btnEDITAR.addActionListener(this);
        this.vista.btnACTUALIZAR.addActionListener(this);
        this.vista.btnELIMINAR.addActionListener(this);
        
        

    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
         //para listar
        if (e.getSource() == vista.btnLISTAR) {
            listar(vista.tabla);
        }
      //Para agregar
      if (e.getSource() == vista.btnGUARDAR) {
          agregar();
          listar(vista.tabla);
      }           
        //Para el boton Editar
        if (e.getSource() == vista.btnEDITAR){ 
            editar();
            }
        //para actualizar
        if (e.getSource() == vista.btnACTUALIZAR){
            actualizar();
             listar(vista.tabla);
            
        }
        //PARA ELIMINAR
        if(e.getSource()==vista.btnELIMINAR){
            eliminar();
            listar( vista.tabla);
            
            

            
        }
        
    }
    
    public void actualizar(){
        int id=Integer.parseInt(vista.txtid_clientes.getText());
        String nombre=vista.txtnombre.getText();
        String Ci=vista.txtCi.getText();
        String telefono=vista.txttelefono.getText();
        String correo=vista.txtcorreo.getText();
         
         if (!Validaciones.validarSoloLetras(nombre,"El Nombre no puede estar vacio")){
                return;
            }
         
            if (!Validaciones.validarSoloNumeros(Ci,"El CI no puede estar vacio")){
                return;
            }
             if (!Validaciones.validarSoloNumeros(telefono ,"El tefono no puede estar vacio")){
                return;
            }
              
              if
               (!Validaciones.validarCorreo(correo)){
                return;
            } 
       
          
         
         
        p.setId(id);
        p.setNombre(nombre);
        p.setCi(Ci);
        p.setTelefono(telefono);
         p.setCorreo(correo);
         
        int r = control.Actualizar(p);
        if (r==1){
        JOptionPane.showMessageDialog(vista,"Cliente actualizado");
    }else{
           JOptionPane.showMessageDialog(vista,"ERROR!!!") ;
        }
         
    } 
    public void editar(){
        int fila = vista.tabla.getSelectedRow();
            if (fila == -1){ 
                JOptionPane.showMessageDialog(vista,"Tieneq seleccionar una fila");
            }else { 
                int id=Integer.parseInt(( String)vista.tabla.getValueAt(fila,0).toString());
                String nombre=(String)vista.tabla.getValueAt(fila,1);
                String Ci=(String)vista.tabla.getValueAt(fila,2);
                String telefono=(String)vista.tabla.getValueAt(fila,3);
                String correo= vista.tabla.getValueAt(fila,4).toString();
                
                 
         if (!Validaciones.validarSoloLetras(nombre,"El nombre no puede estar vacio")){
                return;
            }
         
            if (!Validaciones.validarSoloNumeros(Ci,"El CI no puede estar vacio")){
                return;
            }
             if (!Validaciones.validarSoloNumeros(telefono ,"El telefono no puede estar vacio")){
                return;
            }
              if (!Validaciones.validarCorreo(correo)){
                return;
            }
          
             
          
                
                vista.txtid_clientes.setText(""+id);
                vista.txtnombre.setText(nombre);
                vista.txtCi.setText(Ci);
                vista.txttelefono.setText(telefono);
                vista.txtcorreo.setText(correo);
                
               } 
    }     
       
    public void agregar(){
        String nombre = vista.txtnombre.getText();
        String Ci = vista.txtCi.getText();
        String telefono = vista.txttelefono.getText();
        String correo = vista.txtcorreo.getText();
        
        
         
                 
         if (!Validaciones.validarSoloLetras(nombre,"El nombre no puede estar vacio")){
                return;
            }
         
            if (!Validaciones.validarSoloNumeros(Ci,"El CI no puede estar vacio")){
                return;
            }
             if (!Validaciones.validarSoloNumeros(telefono ,"El telefono no puede estar vacio")){
                return;
            }
              if (!Validaciones.validarCorreo(correo)){
                return;
            }
        
        p.setNombre(nombre);
        p.setCi(Ci);
        p.setTelefono(telefono);
        p.setCorreo(correo);
        
        int r=control.agregarDAO(p);
        if (r==1){
            
            JOptionPane.showMessageDialog(vista, "Cliente Agregado Correctamente");
        }else{
            JOptionPane.showMessageDialog(vista, "ERROR!!!");

        }
    }
    
    
    public void listar(JTable tabla) {
        modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        List<Clientes> lista = control.listar();
        Object[] object = new Object[5];
        for (int i = 0; i < lista.size(); i++) {
            object[0] = lista.get(i).getId();
            object[1] = lista.get(i).getNombre();
            object[2] = lista.get(i).getCi();
            object[3] = lista.get(i).getTelefono();
            object[4] = lista.get(i).getCorreo();
            
            modelo.addRow(object);
        }
        vista.tabla.setModel(modelo);
    }
    
    public void eliminar(){
                    int fila = vista .tabla.getSelectedRow();
            if (fila == -1){
                JOptionPane.showMessageDialog(vista,"Debe seleccionar una fila");
                
               } else {
                 int id = Integer.parseInt((String)vista.tabla.getValueAt(fila, 0) .toString());
                 control.eliminar(id);
                 JOptionPane.showMessageDialog(vista,"Clientes eliminado correctamente");
                
            }
    }
    
    
}
