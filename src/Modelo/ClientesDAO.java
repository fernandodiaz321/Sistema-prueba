/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import Util.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ClientesDAO {
    ConexionBD conectar = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    //METODO PARA EL BOTON LISTAR
    public List<Clientes> listar() {
        List<Clientes>datos = new ArrayList<>();
        String sql = "select * from clientes";
        try{
            con = conectar.conectar();
            ps = con.prepareStatement(sql);
            rs=ps.executeQuery();
            
            while (rs.next()){
                Clientes u = new Clientes ();
                u.setId(rs.getInt(1));
                u.setNombre(rs.getString(2));
                u.setCi(rs.getString(3));
                u.setTelefono(rs.getString(4));
                u.setCorreo(rs.getString(5));
                datos.add(u);           
            }
        } catch (Exception e){
            e.printStackTrace(); 
        }finally {
        try { if (rs != null) rs.close(); } catch (Exception e) {}
        try { if (ps != null) ps.close(); } catch (Exception e) {}
        try { if (con != null) con.close(); } catch (Exception e) {}
        }
        return datos;
    }
    
    //METODO PARA EL BOTON AGREGAR
    public int agregarDAO (Clientes u){
        String sql = "insert into Clientes (Nombre, Ci, telefono,correo) values (?,?,?,?) ";
        try{
            
            con = conectar.conectar();
            ps = con.prepareStatement(sql);
            
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCi());
            ps.setString(3, u.getTelefono());
            ps.setString(4 , u.getCorreo());
            ps.executeUpdate();
        }catch (Exception e){
            e.printStackTrace(); 
        }finally {
        try { if (ps != null) ps.close(); } catch (Exception e) {}
        try { if (con != null) con.close(); } catch (Exception e) {}
        }
        return 1;
    }
    
    //METODO´PARA EL BOTON ACTUALIZAR
    public int Actualizar  (Clientes u){
        String sql = "update clientes set Nombre=? ,Ci=? ,telefono=?,correo=? where id=?";
        try {
           con=conectar.conectar();
           ps=con.prepareStatement(sql);
           ps.setString(1,u.getNombre());
           ps.setString(2,u.getCi());
           ps.setString(3,u.getTelefono());
           ps.setString(4 , u.getCorreo());
           ps.setInt(5,u.getId());
           
           
          ps.executeUpdate();          
        }catch(Exception e){
            
        } 
        return 1;
    }
    //METODO PARA ELIMINAR
    public void eliminar (int id){
        String sql ="delete from clientes where id_cliente ="+id;
        try {
            
            con=conectar.conectar();
            ps=con.prepareStatement(sql);
            ps.executeUpdate();           
           } catch(Exception  e) {
                                                   
        }
    }
}
