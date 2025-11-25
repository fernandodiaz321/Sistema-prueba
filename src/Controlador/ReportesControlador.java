/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.ReportesDAO;
import Vista.VistaReportes;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReportesControlador implements ActionListener{
    
     VistaReportes vista;
     ReportesDAO modelo =new ReportesDAO();
     
     public ReportesControlador(VistaReportes v){
         this.vista = v;
         this.vista.btnUsuarios.addActionListener(this);
     }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==vista.btnUsuarios){
            modelo. generarReporte("ReporteUsuarios");
            
        }
        
    }
}
