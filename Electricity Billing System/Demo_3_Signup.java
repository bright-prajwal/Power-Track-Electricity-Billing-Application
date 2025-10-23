package electricitiy.billing.system;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class Demo_3_Signup extends JFrame implements ActionListener {
    JButton back, create;
    Choice AccountType;
    JTextField meter, username, name, password;

    Demo_3_Signup() {


        super("Signup Page");

        // panel
        setBounds(340, 140, 701, 371);
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setSize(700, 400);
        // panel.setBackground(Color.LIGHT_GRAY);

        panel.setBackground(new Color(255, 255, 255, 255));
        panel.setBounds(300, 100, 700, 400);
        panel.setBorder(new TitledBorder(new LineBorder(new Color(0, 80, 239), 2), "Create Account",
                TitledBorder.LEADING, TitledBorder.TOP, null, new Color(172, 216, 230)));
        add(panel);

        // User Infromation

        JLabel haeding = new JLabel("Create Account As :");
        haeding.setBounds(100, 50, 140, 20);

        panel.add(haeding);

        AccountType = new Choice();
        AccountType.add("Admin");
        AccountType.add("Customer");
        AccountType.setForeground(Color.green);
        AccountType.setBounds(260, 50, 200, 50);

        // AccountType.addFocusListener(null);
        panel.add(AccountType);

        JLabel lbm_Meter = new JLabel("Meter Number :");
        lbm_Meter.setBounds(110, 100, 140, 20);
        lbm_Meter.setVisible(false);
        panel.add(lbm_Meter);

        meter = new JTextField();
        meter.setBounds(260, 100, 205, 25);
        meter.setVisible(false);
        panel.add(meter);

        JLabel lblusername = new JLabel("User Name :");
        lblusername.setBounds(100, 150, 140, 20);
        panel.add(lblusername);

        username = new JTextField();
        username.setBounds(260, 150, 205, 25);
        panel.add(username);

        JLabel name1 = new JLabel("Name :");
        name1.setBounds(100, 200, 140, 20);
        panel.add(name1);

        name = new JTextField();
        name.setBounds(260, 200, 205, 25);
        panel.add(name);

        meter.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent fe) {
            }

            @Override
            public void focusLost(FocusEvent fe) {

                try {
                    Demo_4_Conn c = new Demo_4_Conn();
                    ResultSet rs = c.s.executeQuery("select * from login where Meter_No = '" + meter.getText() + "'");
                    while (rs.next()) {
                        name.setText(rs.getString("Name"));
                    }
                } catch (Exception e) {

                    e.printStackTrace();
                }
            }
        });

        JLabel PassWord1 = new JLabel("PassWord");
        PassWord1.setBounds(100, 250, 205, 25);
        panel.add(PassWord1);

        password = new JTextField();
        password.setBounds(260, 250, 205, 25);
        panel.add(password);

        AccountType.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                String user = AccountType.getSelectedItem();
                if (user.equals("Customer")) {
                    lbm_Meter.setVisible(true);
                    meter.setVisible(true);
                    name.setEditable(false);

                } else {
                    lbm_Meter.setVisible(false);
                    meter.setVisible(false);
                    name.setEditable(true);

                }
            }
        });

        create = new JButton("Create");
        create.setBackground(new Color(91, 127, 222));
        create.setForeground(new Color(255, 255, 255, 255));
        create.addActionListener(this);
        create.setBounds(150, 300, 120, 25);
        panel.add(create);

        back = new JButton("Back");
        back.setBackground(new Color(224, 9, 89));
        back.setForeground(new Color(255, 255, 255, 255));
        back.setBounds(330, 300, 121, 25);
        back.addActionListener(this);
        panel.add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/signupimage.png"));
        Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(450, 30, 250, 250);
        panel.add(image);

        add(panel);

        setVisible(true);

    }

    public static void main(String args[]) {
        new Demo_3_Signup();
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        // 'actionPerformed'");

        if (ae.getSource() == create) {
            String atype = AccountType.getSelectedItem();
            String sursername = username.getText();
            String sname = name.getText();
            String spass = password.getText();
            String smetr = meter.getText();
            try {
                Demo_4_Conn c = new Demo_4_Conn();
                // String query = null;
                if (atype.equals("Admin")) {
                    String query = "insert into login values('" + smetr + "','" + sursername + "','" + sname + "','"
                            + spass
                            + "','" + atype + "')";
                    c.s.execute(query);
                    JOptionPane.showMessageDialog(null, "Account Created succesfully");
                    setVisible(false);
                    new Demo_2_Login2();
                } else {
                    String query = "update login set Username ='" + sursername + "',Password='" + spass + "',User='"
                            + atype
                            + "' where Meter_No ='" + smetr + "'";

                    String query1 = "select * from customer where Meter_No = '" + smetr + "'";
                    ResultSet rs = c.s.executeQuery(query1);

                    if (rs.next()) {
                        String meter = rs.getString("Meter_No");
                        c.s.execute(query);
                        JOptionPane.showMessageDialog(null, "Account Created succesfully");
                        setVisible(false);
                        new Demo_2_Login2();

                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid Information");

                    }
                }
                // c.s.execute(query);
                // JOptionPane.showMessageDialog(null, "Account Created succesfully");
                // setVisible(false);
                // new Demo_2_Login2();

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == back) {
            setVisible(false);
            new Demo_2_Login2();
        }
    }

}