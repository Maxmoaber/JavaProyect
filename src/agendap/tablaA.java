/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agendap;
import java.sql.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;


import javax.swing.table.DefaultTableModel;


/**
 *
 * @author emili
 */


public class tablaA {
    
    private IAagenda agenda;
    
    
    
    public static void main(String[] args) {
        
          Connection con = null;
          
         
         
        try {
            
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hellow_mysql", "root","root1324");
            String selectSQL = "SELECT nombre, apellido, direccion, dni, correo, telefono,userid FROM agenda";
            PreparedStatement stmt = con.prepareStatement(selectSQL);
            ResultSet rs = stmt.executeQuery();

                  // Crea un DefaultTableModel para la tabla
            DefaultTableModel modelo = new DefaultTableModel();
            JTable table = new JTable(modelo);
            JButton atras = new JButton("<- atras");
            JScrollPane scrollPane = new JScrollPane(table);
            
            // Agrega las columnas al modelo
            modelo.addColumn("nombre");
            modelo.addColumn("apellido");
            modelo.addColumn("direccion");
            modelo.addColumn("dni");
            modelo.addColumn("correo");
            modelo.addColumn("telefono");
            modelo.addColumn("userid");

            // Agrega los datos a la tabla
                           
            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                String direccion = rs.getString("direccion");
                String dni = rs.getString("dni");
                String correo = rs.getString("correo");
                String telefono = rs.getString("telefono");
                String userid = rs.getString("userid");
                modelo.addRow(new Object[]{nombre, apellido,direccion,dni,correo,telefono,userid});
                System.out.println(nombre +" "+ apellido +" "+ direccion+" "+dni+" "+correo+" "+telefono+" "+userid);
                }
            
            
            // Crea un JFrame para mostrar la tabla
            JFrame frame = new JFrame("Datos desde MySQL");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());
            frame.add(atras,BorderLayout.SOUTH);
            frame.add(scrollPane, BorderLayout.CENTER);
            
            
            atras.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // Ejecuta la nueva clase
                    IAagenda agenda = new IAagenda();
                    agenda.setVisible(true);
                    
                    // Cierra la ventana actual
                    frame.dispose();
                }
            });
            frame.pack();
            frame.setVisible(true);
            // Cierra la conexión
            rs.close();
            stmt.close();
            con.close();
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        
        
        
    }

    
}
