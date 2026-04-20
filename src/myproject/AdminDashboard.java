package myproject;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard {

    AdminDashboard(){

        JFrame f = new JFrame("Admin Dashboard");
        f.setSize(300,300);
        f.setLayout(new GridLayout(5,1,10,10));
        
        JButton view = new JButton("View");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete");

        f.add(view);
        f.add(update);
        f.add(delete);

        f.setVisible(true);

        view.addActionListener(e -> new ViewPage());
        update.addActionListener(e -> new UpdatePage());
        delete.addActionListener(e -> new DeletePage());
    }
}