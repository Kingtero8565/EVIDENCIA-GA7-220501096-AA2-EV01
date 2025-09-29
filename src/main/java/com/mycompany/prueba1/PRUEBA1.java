package com.mycompany.prueba1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PRUEBA1 {

    public static void main(String[] args) {
        String usuario="root";
        String password="Mbappe109090";
        String url="jdbc:mysql://127.0.0.1:3306/proyectof";
        Connection conexion;
        Statement statament;
        ResultSet rs;
        
        try {
            conexion = DriverManager.getConnection(url, usuario, password);
            statament = conexion.createStatement();
            rs = statament.executeQuery("SELECT * FROM Productos");
            while(rs.next()) {System.out.println(rs.getString("nombre"));}
            
            //insercion de datos
            statament.execute("INSERT INTO Productos (id_Proveedor, nombre, tipo, descripcion, marca, stock, precio_venta, precio_compra, fecha, hora) VALUES (1, 'Azucar Morena 500g', 'Grano', 'Azucar Morena Premium', 'Providencia', 100, 2500, 1800, CURDATE(), CURTIME())");
            System.out.println();
            rs = statament.executeQuery("SELECT * FROM Productos");
            while(rs.next()) {System.out.println(rs.getString("nombre"));}
           
            //actualizacion de datos
            statament.execute("UPDATE Productos SET nombre = 'Azucar Blanca 500g', descripcion = 'Azucar Blanca Premium' WHERE nombre = 'Azucar Morena 500g' ");
            System.out.println();
            rs = statament.executeQuery("SELECT * FROM Productos");
            while(rs.next()) {System.out.println(rs.getString("nombre"));}
            
            
            //eliminacion de datos
            statament.execute("DELETE FROM Productos WHERE nombre = 'Azucar Blanca 500g'");
            System.out.println();
            rs = statament.executeQuery("SELECT * FROM Productos");
            while(rs.next()) {System.out.println(rs.getString("nombre"));}
          
            
        } catch (SQLException ex) {
            Logger.getLogger(PRUEBA1.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
