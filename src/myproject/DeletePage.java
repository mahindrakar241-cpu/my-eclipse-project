package myproject;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class DeletePage {
    DeletePage(){

        JFrame f = new JFrame("Delete Complaint");
        f.setSize(300,150);
        f.setLayout(new GridLayout(2,2));

        JTextField id = new JTextField();
        JButton del = new JButton("Delete");

        f.add(new JLabel("ID")); f.add(id);
        f.add(del);

        f.setVisible(true);

        del.addActionListener(e -> {
            try{
                Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/complaint_db","root","root");

                PreparedStatement ps = con.prepareStatement(
                "DELETE FROM complaints WHERE id=?");

                ps.setInt(1,Integer.parseInt(id.getText()));
                ps.executeUpdate();

                JOptionPane.showMessageDialog(f,"Deleted");

            }catch(Exception ex){}
        });
    }
}