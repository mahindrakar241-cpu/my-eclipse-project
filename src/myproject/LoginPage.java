package myproject;

import javax.swing.*;
import java.awt.*;

public class LoginPage {

    public static void main(String[] args) {

        JFrame f = new JFrame("Login");
        f.setSize(320,250);
        f.setLayout(new GridLayout(5,2,10,10));

        JTextField user = new JTextField();
        JPasswordField pass = new JPasswordField();

        JButton adminBtn = new JButton("Admin Login");
        JButton userBtn = new JButton("User Login");

        f.add(new JLabel("Username"));
        f.add(user);
        f.add(new JLabel("Password (Admin only)"));
        f.add(pass);

        f.add(adminBtn);
        f.add(userBtn);

        f.setVisible(true);

        // ADMIN LOGIN
        adminBtn.addActionListener(e -> {
            String u = user.getText();
            String p = new String(pass.getPassword());

            if(u.equals("admin") && p.equals("123")){
                new AdminDashboard();
                f.dispose();
            } else {
                JOptionPane.showMessageDialog(f,"Wrong Admin Login");
            }
        });

        // USER LOGIN
        userBtn.addActionListener(e -> {
            String u = user.getText();

            if(!u.isEmpty()){
                new UserDashboard();
                f.dispose();
            } else {
                JOptionPane.showMessageDialog(f,"Enter Username");
            }
        });
    }
}