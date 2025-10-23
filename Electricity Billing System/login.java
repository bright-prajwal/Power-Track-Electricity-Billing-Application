package electricitiy.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

class Demo_5_Conn {
    Connection c;
    Statement s;

    Demo_5_Conn() {
        // Class.forName("com.mysql.cj.jdbc.Driver");
        try {
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/collage", "root", "Prajwal9075@#");
            s = c.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}

public class login extends JFrame implements ActionListener {

    JTextField id, name, dis;
    Choice satus;
    JButton save1;

    login() {
        super("Prajwal Hon"); // super must be first Constructor

        // change color frame
        // all access all frame
        // getContentPane().setBackground(Color.CYAN);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bb.jpg"));
        JLabel backgrround = new JLabel(i1);

        setLayout(null);

        JLabel username = new JLabel("Project Id");
        username.setFont(new Font("Segoe UI", 0, 20));
        username.setBounds(30, 20, 100, 20);
        add(username);

        // create input Field Enter information form user to get
        // using JTextField Function

        id = new JTextField();
        id.setBounds(150, 20, 150, 20);
        add(id);

        JLabel Mname = new JLabel("Project Name");
        Mname.setFont(new Font("Tahoma", Font.PLAIN, 15));
        Mname.setBounds(30, 60, 100, 20);
        add(Mname);

        name = new JTextField();
        name.setBounds(150, 60, 150, 20);
        add(name);

        JLabel MDis = new JLabel("Project Dis");
        MDis.setFont(new Font("Tahoma", Font.PLAIN, 20));
        MDis.setBounds(30, 100, 100, 20);
        add(MDis);

        dis = new JTextField();
        dis.setBounds(150, 100, 150, 20);
        add(dis);

        JLabel Mstaus = new JLabel("Satus");
        Mstaus.setFont(new Font("", Font.PLAIN, 20));
        Mstaus.setBounds(30, 140, 100, 20);
        add(Mstaus);

        satus = new Choice();
        satus.add("Pending");
        satus.add("Com");
        // satus.setFont(new Font("Tahoma", Font.PLAIN, 20));
        satus.setBounds(150, 140, 150, 20);
        add(satus);

        save1 = new JButton("Save");
        save1.setBackground(new Color(91, 127, 222));
        save1.setForeground(new Color(255, 255, 255, 255));
        save1.addActionListener(this);
        save1.setBounds(70, 180, 121, 25);
        add(save1);

        setSize(400, 400);
        setLocation(100, 50);
        setVisible(true);

    }

    public static void main(String[] args) {
        new login();

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == save1) {
            String sname = name.getText();
            String sid = id.getText();
            String Sdis = dis.getText();
            String ssatus = satus.getSelectedItem();
            try {
                Demo_5_Conn c = new Demo_5_Conn();
                // String query = null;

                String query = "insert into project values('" + sid + "','" + sname + "','" + Sdis + "','"
                        + ssatus + "')";
                c.s.execute(query);
                JOptionPane.showMessageDialog(null, "Account Created succesfully");
                setVisible(false);
            } catch (Exception ae) {
                ae.printStackTrace();

            }

        }
    }
}
