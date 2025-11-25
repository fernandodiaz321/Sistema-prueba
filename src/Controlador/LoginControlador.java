
package Controlador;

import Modelo.LoginDao;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Vista.VistaLogin;
import Modelo.Usuarios;
import Util.Validaciones;
import Vista.VistaMenu;
import javax.swing.JOptionPane;


public class LoginControlador implements ActionListener {
    VistaLogin vista = new VistaLogin();
    LoginDao dao = new LoginDao();
    
    public LoginControlador(VistaLogin vista){
        this.vista=vista;
        this.dao=new LoginDao();
        this.vista.btnLogin.addActionListener(this);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        
        if(e.getSource() ==vista.btnLogin){
            String usuario = vista.txtUsuario.getText();
            String contraseña = new String (vista.txtContraseña.getText());
            
            
             //VALIDACIONES
            if (!Validaciones.validarCampoVacio(usuario,"El ususario no puede estar vacio")){
                return;
            }
            if (!Validaciones.validarCampoVacio(contraseña,"la contraseña no puede estar vacio")){
                return;
            }
            
             if (!Validaciones.validarLongitudCampo(usuario,5 ,"El usuario no puede estar vacio")){
                return;
            }
              if (!Validaciones.validarLongitudCampo(contraseña,5 ,"La contraseña no puede estar vacio")){
                return;
            }
            
              
            
            
            
            
             Usuarios u = dao.login(usuario,contraseña);
            
           
            
            
            
            
            
            if(u !=null){
                VistaMenu v = new VistaMenu ();
                v.setVisible (true);
                v.setLocationRelativeTo(v);
                vista.dispose();
                
            }else{
                
              JOptionPane.showMessageDialog(vista,"usuario o contraseña incorrectos");
            }
        }
        
    }

}
