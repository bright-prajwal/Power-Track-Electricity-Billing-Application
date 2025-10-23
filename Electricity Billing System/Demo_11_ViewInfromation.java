package electricitiy.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Demo_11_ViewInfromation extends JFrame implements ActionListener {

    JButton back;

    Demo_11_ViewInfromation(String metre) {
        super("View Infromation");
        setBounds(250, 20, 850, 650);
        getContentPane().setBackground(Color.white);
        setLayout(null);

        JLabel heading = new JLabel("View Customer Infromation");
        heading.setBounds(250, 0, 500, 40);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 25));
        add(heading);

        JLabel lblname = new JLabel("Name ");
        lblname.setBounds(70, 80, 100, 30);
        add(lblname);

        JLabel name = new JLabel("");
        name.setBounds(250, 80, 100, 20);
        add(name);

        JLabel lblmeter_no = new JLabel("Meter Number ");
        lblmeter_no.setBounds(70, 130, 100, 30);
        add(lblmeter_no);

        JLabel meter_no = new JLabel("");
        meter_no.setBounds(250, 130, 100, 30);
        add(meter_no);

        JLabel lblAddress = new JLabel("Address");
        lblAddress.setBounds(70, 180, 100, 30);
        add(lblAddress);

        JLabel Address = new JLabel("");
        Address.setBounds(250, 180, 100, 30);
        add(Address);

        JLabel lblcity = new JLabel("City ");
        lblcity.setBounds(70, 230, 100, 30);
        add(lblcity);

        JLabel City = new JLabel("");
        City.setBounds(250, 230, 100, 30);
        add(City);

        JLabel lblstate = new JLabel("State");
        lblstate.setBounds(500, 80, 100, 30);
        add(lblstate);

        JLabel State = new JLabel("");
        State.setBounds(650, 80, 100, 30);
        add(State);

        JLabel lblemail = new JLabel("Email");
        lblemail.setBounds(500, 130, 100, 30);
        add(lblemail);

        JLabel Email = new JLabel("");
        Email.setBounds(650, 130, 100, 30);
        add(Email);

        JLabel lblphone = new JLabel("Phone No");
        lblphone.setBounds(500, 180, 100, 30);
        add(lblphone);

        JLabel Phone = new JLabel("");
        Phone.setBounds(650, 180, 100, 30);
        add(Phone);

        try {

            Demo_4_Conn c = new Demo_4_Conn();
            ResultSet rs = c.s.executeQuery("select * from customer where Meter_No='" + metre + "'");

            while (rs.next()) {
                name.setText(rs.getString("Name"));
                meter_no.setText(rs.getString("Meter_No"));
                Address.setText(rs.getString("Address"));
                City.setText(rs.getString("City"));
                State.setText(rs.getString("State"));
                Email.setText(rs.getString("Email"));
                Phone.setText(rs.getString("Phone_No"));

            }

        } catch (Exception e) {
            // TODO: handle exception
        }

        back = new JButton("Back");
        add(back);

        back = new JButton("Cancel");
        back.addActionListener(this);
        back.setForeground(new Color(255, 255, 255, 255));
        back.setBackground(new Color(224, 9, 89));
        back.setBounds(320, 300, 113, 25);
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/viewcustomer.jpg"));
        Image i2 = i1.getImage().getScaledInstance(600, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(20, 350, 600, 300);
        add(image);

        setVisible(true);

    }

    public static void main(String[] args) {
        new Demo_11_ViewInfromation("");

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
    }

}
