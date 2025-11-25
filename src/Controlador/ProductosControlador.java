/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;


import Modelo.Productos;
import Modelo.ProductosDao;
import Modelo.ProductosDao;
import Util.Validaciones;
import Vista.VistaProductos;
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
public class ProductosControlador implements ActionListener {
    
    VistaProductos vista = new VistaProductos();
    Productos p = new Productos();
   ProductosDao control = new ProductosDao();
    DefaultTableModel modelo = new DefaultTableModel();
    
    public ProductosControlador (VistaProductos v){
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
        int id=Integer.parseInt(vista.txtid_producto.getText());
        String nombre=vista.txtnombre.getText();
        String marca=vista.txtmarca.getText();
        String tipo=vista.txttipo.getText();
        String precio=vista.txtprecio.getText();
         
         if (!Validaciones.validarSoloLetras(nombre,"El Nombre no puede estar vacio")){
                return;
            }
         
            if (!Validaciones.validarSoloLetras(marca,"Elmarca no puede estar vacio")){
                return;
            }
             if (!Validaciones.validarSoloLetras(tipo ,"El tipo no puede estar vacio")){
                return;
            }
              if (!Validaciones.validarSoloNumeros(precio ,"El precio no puede estar vacio")){
                return;
            }
              
              
       
          
         
         
        p.setId(id);
        p.setNombre(nombre);
        p.setMarca(marca);
        p.setTipo(tipo);
         p.setPrecio(precio);
         
        int r = control.Actualizar(p);
        if (r==1){
        JOptionPane.showMessageDialog(vista,"producto actualizado");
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
                String marca=(String)vista.tabla.getValueAt(fila,2);
                String tipo=(String)vista.tabla.getValueAt(fila,3);
                String precio= vista.tabla.getValueAt(fila,4).toString();
                
        if (!Validaciones.validarSoloLetras(nombre,"El Nombre no puede estar vacio")){
                return;
            }
         
            if (!Validaciones.validarSoloLetras(marca,"Elmarca no puede estar vacio")){
                return;
            }
             if (!Validaciones.validarSoloLetras(tipo ,"El tipo no puede estar vacio")){
                return;
            }
              if (!Validaciones.validarSoloNumeros(precio ,"El precio no puede estar vacio")){
                return;
            }
          
             
          
                
                vista.txtid_producto.setText(""+id);
                vista.txtnombre.setText(nombre);
                vista.txtmarca.setText(marca);
                vista.txttipo.setText(tipo);
                vista.txtprecio.setText(precio);
                
               } 
    }     
       
    public void agregar(){
        String nombre = vista.txtnombre.getText();
        String marca = vista.txtmarca.getText();
        String tipo = vista.txttipo.getText();
        String precio = vista.txtprecio.getText();
        
        
         
         if (!Validaciones.validarSoloLetras(nombre,"El Nombre no puede estar vacio")){
                return;
            }
         
            if (!Validaciones.validarSoloLetras(marca,"Elmarca no puede estar vacio")){
                return;
            }
             if (!Validaciones.validarSoloLetras(tipo ,"El tipo no puede estar vacio")){
                return;
            }
              if (!Validaciones.validarSoloNumeros(precio ,"El precio no puede estar vacio")){
                return;
            }
        
        p.setNombre(nombre);
        p.setMarca(marca);
        p.setTipo(tipo);
        p.setPrecio(precio);
        
        int r=control.agregarDAO(p);
        if (r==1){
            
            JOptionPane.showMessageDialog(vista, "producto Agregado Correctamente");
        }else{
            JOptionPane.showMessageDialog(vista, "ERROR!!!");

        }
    }
    
    
    public void listar(JTable tabla) {
        modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        List<Productos> lista = control.listar();
        Object[] object = new Object[5];
        for (int i = 0; i < lista.size(); i++) {
            object[0] = lista.get(i).getId();
            object[1] = lista.get(i).getNombre();
            object[2] = lista.get(i).getMarca();
            object[3] = lista.get(i).getTipo();
            object[4] = lista.get(i).getPrecio();
            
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
                 JOptionPane.showMessageDialog(vista,"productos eliminado correctamente");
                
            }
    }
    
    
}
