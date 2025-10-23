package electricitiy.billing.system;

//
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
//import java.sql.*;

public class Demo_2_Login2 extends JFrame implements ActionListener {
    JButton BLogin, BSignup, BCancel;

    JTextField username, password;
    Choice loginin;

    Demo_2_Login2() {

        super("Login Page");


       // Font f = new Font("Serif", Font.BOLD, 30);
        Font f1 = new Font("Serif", Font.BOLD, 20);
        Font f2 = new Font("Serif", Font.BOLD, 15);
        // header
        // JPanel heading;
        // heading = new JPanel();
        // heading.setLayout(null);
        // heading.setBackground(new Color(0, 0, 0, 20));
        // heading.setBounds(0, 0, 1400, 100);

        // JLabel name = new JLabel("Login Page");
        // // name.setForeground(Color.cyan);
        // name.setBounds(600, 2, 1400, 100);
        // // name.setLocation(1, 20);
        // name.setFont(new Font("Segoe UI", 0, 30));
        // // name.setFont(f);
        // heading.add(name);

        JLabel heading1 = new JLabel("login page");
        heading1.setFont(new Font("Segoe UI", 0, 30));
       // heading1.setFont(f);
        heading1.setBounds(600, 25, 400, 50);
        add(heading1);

        // login panle
        JPanel login = new JPanel();
        login.setLayout(null);
        //login.setBounds(getBounds(500,50,700,400));
       login.setSize(700, 400);

        login.setBorder(new TitledBorder(new LineBorder(new Color(0, 80, 239), 2), "Login Account",
                TitledBorder.LEADING, TitledBorder.CENTER, null, new Color(0, 80, 239)));
        login.setBackground(new Color(0, 0, 0, 20));
        login.setBounds(300, 100, 700, 400);

        JLabel username1 = new JLabel("Username");
        username1.setFont(f1);
        // username.setForeground(Color.cyan);
        username1.setFont(new Font("Segoe UI", 0, 20));
        username1.setBounds(260, 20, 100, 20);
        login.add(username1);

        // create input Field Enter information form user to get
        // using JTextField Function

        username = new JTextField();
        username.setFont(f2);
        username.setBounds(380, 20, 250, 30);
        username.setFont(new Font("Segoe UI", 20, 17));
        // J.setBackground(new Color(0, 0, 0, 0));
        login.add(username);

        JLabel password1 = new JLabel("Password");
        password1.setFont(new Font("Segoe UI", 0, 20));
        password1.setBackground(new Color(210, 180, 140));
        // password.setForeground(Color.cyan);
        password1.setBounds(260, 85, 300, 20);
        login.add(password1);

        password = new JTextField();
        password.setFont(f2);
        password.setBounds(380, 85, 250, 30);
        password.setFont(new Font("Segoe UI", 20, 17));
        login.add(password);

        JLabel login_in_as = new JLabel("Login in");
        login_in_as.setFont(new Font("Segoe UI", 0, 20));
        // login_in_as.setFont(f1);
       // login_in_as.setForeground(Color.cyan);
        login_in_as.setBounds(260, 150, 100, 30);
        login.add(login_in_as);

        loginin = new Choice();
        // C.setFont(f1);
        //loginin.setForeground(Color.cyan);
        loginin.setFont(new Font("Segoe UI", 0, 15));
        loginin.add("Admin");
        loginin.add("Customer");
        loginin.setBounds(380, 150, 250, 20);
        login.add(loginin);

//        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/login.png"));
//        Image i2 = i1.getImage().getScaledInstance(16, 16, Image.SCALE_DEFAULT);
//        BLogin = new JButton("Login", new ImageIcon(i2));
        BLogin =new JButton("Login");
        BLogin.setBackground(new Color(224, 9, 89));
        BLogin.setForeground(new Color(255, 255, 255));
        BLogin.setBounds(375, 215, 100, 30);
        BLogin.addActionListener(this);
        login.add(BLogin);

      //  ImageIcon i3 = new ImageIcon(ClassLoader.getSystemResource("icon/cancel.jpg"));
        //Image i4 = i3.getImage().getScaledInstance(16, 16, Image.SCALE_DEFAULT);
       // BCancel = new JButton("Cancel", new ImageIcon(i4));
        BCancel=new JButton("Cancel");
        BCancel.setBackground(new Color(14, 11, 63));
        BCancel.setForeground(new Color(255, 255, 255));
        BCancel.setBounds(525, 215, 100, 30);
        BCancel.addActionListener(this);
        login.add(BCancel);

        // ImageIcon i5 = new ImageIcon(ClassLoader.getSystemResource("icon/signup.png"));
        // Image i6 = i5.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
        // BSignup = new JButton("Signup", new ImageIcon(i6));
        BSignup =new JButton("Signup");
        BSignup.setBounds(450, 280, 100, 30);
        BSignup.setBackground(new Color(49, 92, 217));
        BSignup.setForeground(new Color(255, 255, 255));
        BSignup.addActionListener(this);
        login.add(BSignup);

        // login image

        ImageIcon i7 = new ImageIcon(ClassLoader.getSystemResource("icon1/219325.png"));
        Image i8 = i7.getImage().getScaledInstance(230, 230, Image.SCALE_DEFAULT);
        ImageIcon i9 = new ImageIcon(i8);
        JLabel image = new JLabel(i9);
        image.setBounds(20, 30, 230, 230);
        login.add(image);

        // Backgroud Image set

        // setSize(1400, 650);
        // setExtendedState(JFrame.MAXIMIZED_BOTH);

        // ImageIcon background_imageI1 = new
        // ImageIcon(ClassLoader.getSystemResource("icon1/pexels1.jpg"));
        // Image imgI2 = background_imageI1.getImage().getScaledInstance(1550,
        // 850,Image.SCALE_DEFAULT);

        // ImageIcon tempI3 = new ImageIcon(imgI2);
        // JLabel Image1=new JLabel(tempI3);
        // // JLabel background = new JLabel("", background_image, JLabel.CENTER);
        // // background.setBounds(0, 0, 1400, 650);
        // Image1.add(login);

        // add(Image1);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
         // setBounds(0,50,1400,700);
        setSize(1024, 526); 
        ImageIcon background_image = new ImageIcon("icon1/pexels1-01.jpg");
        Image img = background_image.getImage();
        Image temp = img.getScaledInstance(1500, 650, Image.SCALE_DEFAULT);
        background_image = new ImageIcon(temp);
        JLabel background = new JLabel("", background_image, JLabel.CENTER);
        background.setBounds(0, 0, 1400, 750);
        add(background);
        //background.add(heading);
        background.add(login);
        //getContentPane().setBackground(new Color(0xF49EFF));
        setVisible(true);

    }

    public static void main(String[] args) {
        new Demo_2_Login2();

    }

    @Override
    public void actionPerformed(ActionEvent ae) {
    
        if (ae.getSource() == BLogin) {

            String susrename = username.getText();
            String spassWord = password.getText();
            String usre = loginin.getSelectedItem();

            try {
                Demo_4_Conn c = new Demo_4_Conn();
                String query1 = "select * from login where Username = '" + susrename + "' and Password = '" + spassWord
                        + "'and User = '" + usre + "'";
                ResultSet rs = c.s.executeQuery(query1);

                if (rs.next()) {
                    String meter=rs.getString("Meter_No");
                    setVisible(false);
                    new Demo_5_Project(usre,meter);

                } else {
                    JOptionPane.showMessageDialog(null, "Invalid login");

                }

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == BCancel) {
           setVisible(false);

        } else if (ae.getSource() == BSignup) {
           // setVisible(false);

            new Demo_3_Signup();
        }
    }

}
