/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import Util.ConexionBD;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;


/**
 *
 * @author Sistemas10
 */
public class ReportesDAO {
   
   public void generarReporte(String nombreReporte) { 
      try {
           // conectar base de datosd
           ConexionBD mysql =new ConexionBD();
           Connection con = mysql.conectar();
           
           //cargar el archivo.jasper desde el paquete reportes
           InputStream reporte = getClass().getResourceAsStream("/reportes/" +nombreReporte+".jasper");
           if(reporte==null){
               JOptionPane.showMessageDialog(null,"No se encontro el archivo del reporte");
               return;
           }
           
           //
           HashMap<String , Object> parametros = new HashMap<>();
           parametros.put("TITULO",nombreReporte);
           
           JasperPrint print= JasperFillManager.fillReport(reporte,parametros,con);
           
           JasperViewer.viewReport(print,false);
           
           JFileChooser chooser = new JFileChooser();
           chooser.setDialogTitle("guarda reportecomo PDF");
           chooser.setSelectedFile(new java.io.File(nombreReporte + ".pdf"));
           
           int seleccion = chooser.showSaveDialog(null);
           if(seleccion == JFileChooser.APPROVE_OPTION){
              String rutaPDF= chooser.getSelectedFile().getAbsolutePath();
              
              JasperExportManager.exportReportToPdfFile(print,rutaPDF);
              
               JOptionPane.showMessageDialog(null,"PDF guardado en:" + rutaPDF);
               
           }
           
          }catch(JRException e) {
              e.printStackTrace();
              JOptionPane.showMessageDialog(null,"Error al generar el reporte:" + e.getMessage());
               
           
             
       }
   }     
}
