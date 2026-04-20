package myproject;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddPage {
    AddPage(){

        JFrame f = new JFrame("Add Complaint");
        f.setSize(300,200);
        f.setLayout(new GridLayout(3,2));

        JTextField name = new JTextField();
        JTextField issue = new JTextField();
        JButton add = new JButton("Add");

        f.add(new JLabel("Name")); f.add(name);
        f.add(new JLabel("Issue")); f.add(issue);
        f.add(add);

        f.setVisible(true);

        add.addActionListener(e -> {
            try{
                Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/complaint_db","root","root");

                PreparedStatement ps = con.prepareStatement(
                "INSERT INTO complaints(name,issue,status) VALUES(?,?,?)");

                ps.setString(1,name.getText());
                ps.setString(2,issue.getText());
                ps.setString(3,"Pending");

                ps.executeUpdate();
                JOptionPane.showMessageDialog(f,"Added");

            }catch(Exception ex){}
        });
    }
}
