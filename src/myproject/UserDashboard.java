package myproject;

import javax.swing.*;
import java.awt.*;

public class UserDashboard {

    UserDashboard(){

        JFrame f = new JFrame("User Dashboard");
        f.setSize(300,200);
        f.setLayout(new GridLayout(3,1,10,10));

        JButton add = new JButton("Add");
        JButton view = new JButton("View");

        f.add(add);
        f.add(view);

        f.setVisible(true);

        add.addActionListener(e -> new AddPage());
        view.addActionListener(e -> new ViewPage());
    }
}