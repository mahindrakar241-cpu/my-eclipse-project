package myproject;

import javax.swing.*;
import java.sql.*;

public class ViewPage {
    ViewPage(){

        JFrame f = new JFrame("View Complaints");
        f.setSize(500,300);

        try{
            Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/complaint_db","root","root");

            ResultSet rs = con.createStatement()
            .executeQuery("SELECT * FROM complaints");

            String col[]={"ID","Name","Issue","Status"};

            java.util.Vector data = new java.util.Vector();

            while(rs.next()){
                java.util.Vector row = new java.util.Vector();
                row.add(rs.getInt(1));
                row.add(rs.getString(2));
                row.add(rs.getString(3));
                row.add(rs.getString(4));
                data.add(row);
            }

            JTable table = new JTable(data, new java.util.Vector(java.util.List.of(col)));
            f.add(new JScrollPane(table));

        }catch(Exception e){}

        f.setVisible(true);
    }
}