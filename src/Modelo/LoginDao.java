/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.sql.PreparedStatement;
import Util.ConexionBD;
import java.sql.Connection;
import java.sql.ResultSet;


/**
 *
 * @author Sistemas10
 */
public class LoginDao {
    ConexionBD mysql = new ConexionBD();
    Connection con = mysql.conectar();
    public Usuarios  login (String Usuario, String password){
        Usuarios u = null;
        String sql = "SELECT * FROM usuarios WHERE usuario=? AND contraseña=?";
        try (PreparedStatement ps = con.prepareStatement(sql)){
            String usuario = null;
            
            
            ps.setString(1, usuario);
            ps.setString(2,password);
            
            
            ResultSet rs = ps. executeQuery();
            
            if (rs.next()){
                u = new Usuarios();
                u.setId(rs.getInt("id"));
                u.setUsuario(rs.getString("usuario"));
                u.setContraseña(rs.getString("Contraseña"));
                u.setRol(rs.getString("Rol"));
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return u;
        
    
    
}}
