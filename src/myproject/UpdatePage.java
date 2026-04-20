package myproject;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class UpdatePage {
    UpdatePage(){

        JFrame f = new JFrame("Update Status");
        f.setSize(300,200);
        f.setLayout(new GridLayout(3,2));

        JTextField id = new JTextField();
        JTextField status = new JTextField();
        JButton update = new JButton("Update");

        f.add(new JLabel("ID")); f.add(id);
        f.add(new JLabel("Status")); f.add(status);
        f.add(update);

        f.setVisible(true);

        update.addActionListener(e -> {
            try{
                Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/complaint_db","root","root");

                PreparedStatement ps = con.prepareStatement(
                "UPDATE complaints SET status=? WHERE id=?");

                ps.setString(1,status.getText());
                ps.setInt(2,Integer.parseInt(id.getText()));

                ps.executeUpdate();
                JOptionPane.showMessageDialog(f,"Updated");

            }catch(Exception ex){}
        });
    }
}