package electricitiy.billing.system;

import java.sql.ResultSet;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Demo_16_DeleteCustomer extends JFrame implements ActionListener {
    Choice meternumber;
    JLabel Name1, address, City, state, Email, phone;
    JButton Delete, back;
    String metre;

    Demo_16_DeleteCustomer(String metre) {
        super("Delete Customer ");
        this.metre = metre;

        setLayout(null);
        setBounds(250, 50, 900, 600);

        JLabel heading = new JLabel("Delete Customer");
        heading.setFont(new Font("Tahom", Font.BOLD, 24));
        heading.setBounds(120, 5, 400, 30);
        add(heading);

        JLabel lblmeter_no = new JLabel("Meter No");
        lblmeter_no.setBounds(35, 80, 200, 20);
        add(lblmeter_no);

        meternumber = new Choice();
        try {
            Demo_4_Conn c = new Demo_4_Conn();
            ResultSet rs = c.s.executeQuery("select * from customer");
            while (rs.next()) {
                meternumber.add(rs.getString("Meter_No"));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        meternumber.setBounds(300, 80, 200, 20);
        add(meternumber);

        JLabel lblname = new JLabel("Name");
        lblname.setBounds(35, 130, 200, 20);
        add(lblname);

        Name1 = new JLabel("");
        Name1.setBounds(300, 130, 200, 20);
        add(Name1);

        JLabel lblAddress = new JLabel("Address");
        lblAddress.setBounds(35, 180, 200, 20);
        add(lblAddress);

        address = new JLabel("");
        address.setBounds(300, 180, 150, 25);
        add(address);

        JLabel lblcity = new JLabel("City");
        lblcity.setBounds(35, 230, 200, 20);
        add(lblcity);

        City = new JLabel("");
        City.setBounds(300, 230, 200, 20);
        add(City);

        JLabel lblstate = new JLabel("State");
        lblstate.setBounds(35, 280, 200, 20);
        add(lblstate);

        state = new JLabel("");
        state.setBounds(300, 280, 200, 20);
        add(state);

        JLabel lblemail = new JLabel("Email");
        lblemail.setBounds(35, 330, 200, 20);
        add(lblemail);

        Email = new JLabel("");
        Email.setForeground(new Color(224, 9, 89));
        Email.setBounds(300, 330, 200, 20);
        add(Email);

        JLabel lblphone = new JLabel("Phone");
        lblphone.setBounds(35, 380, 200, 20);
        add(lblphone);

        phone = new JLabel("");
        phone.setForeground(new Color(224, 9, 89));
        phone.setBounds(300, 380, 200, 20);
        add(phone);

        back = new JButton("Back");
        back.addActionListener(this);
        back.setForeground(new Color(255, 255, 255, 255));
        back.setBackground(new Color(224, 9, 89));
        back.setBounds(200, 420, 113, 25);
        back.addActionListener(this);
        add(back);

        meternumber.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                try {
                    Demo_4_Conn c = new Demo_4_Conn();
                    ResultSet rs = c.s.executeQuery(
                            "select * from customer where Meter_No ='" + meternumber.getSelectedItem() + "'");
                    while (rs.next()) {
                        Name1.setText(rs.getString("Name"));
                        address.setText(rs.getString("Address"));
                        City.setText(rs.getString("City"));
                        state.setText(rs.getString("State"));
                        Email.setText(rs.getString("Email"));
                        phone.setText(rs.getString("Phone_No"));

                    }

                } catch (Exception ae) {
                    ae.printStackTrace();
                }

            }
        });

        Delete = new JButton("Delete");
        Delete.addActionListener(this);
        Delete.setForeground(new Color(255, 255, 255));
        Delete.setBackground(new Color(91, 127, 222));
        Delete.setBounds(75, 420, 113, 25);
        Delete.addActionListener(this);
        add(Delete);

        getContentPane().setBackground(new Color(0xFFFFFF));

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon1/pop (1).png"));
        Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        //image.setSize(600,300);
        image.setBounds(530, 100, 250, 250);
        add(image);

        setVisible(true);

    }

    public static void main(String[] args) {
        new Demo_16_DeleteCustomer("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == Delete) {
            String Mmeter = meternumber.getSelectedItem();

            try {
                Demo_4_Conn c = new Demo_4_Conn();

                String query = "Delete from customer where Meter_no='" + Mmeter + "'";
                //String query1 = "Delete from customer where Meter_no='" + Mmeter + "'";

                c.s.executeUpdate(query);
                //c.s.executeUpdate(query1);
                JOptionPane.showMessageDialog(null, "Customer Account Deleted succesfully");
                setVisible(false);

            } catch (Exception sae) {
                sae.printStackTrace();
            }

        } else if (e.getSource() == back) {
            setVisible(false);

        }
    }
}
