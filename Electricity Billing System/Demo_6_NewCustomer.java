package electricitiy.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Demo_6_NewCustomer extends JFrame implements ActionListener {

    JTextField tfname, tfaddress, tfstate, tfcity, tfemail, tfphone;
    JLabel lblmetr;
    JButton Next, Cancel;

    Demo_6_NewCustomer() {

        super("New Customer");

        setSize(850, 550);
        setLocation(250, 80);

        JPanel p = new JPanel();
        p.setLayout(null);
        p.setBackground(Color.WHITE);
        add(p);

        JLabel H = new JLabel("NEW CUSTOMER");
        H.setBounds(250, 10, 200, 25);
        H.setFont(new Font("Tahoma", Font.PLAIN, 24));
        p.add(H);

        JLabel Cname = new JLabel("Customer Name");
        Cname.setBounds(150, 80, 100, 20);
        // Cname.setFont(new Font("Tahoma",Font.PLAIN,24));
        p.add(Cname);

        tfname = new JTextField();
        tfname.setBounds(300, 80, 200, 20);
        p.add(tfname);

        JLabel meterno = new JLabel("Meter Number");
        meterno.setBounds(150, 120, 100, 20);
        // Cname.setFont(new Font("Tahoma",Font.PLAIN,24));
        p.add(meterno);

        lblmetr = new JLabel("");
        lblmetr.setBounds(300, 120, 200, 20);
        p.add(lblmetr);

        Random ran = new Random();
        long number = ran.nextLong() % 1000000;
        lblmetr.setText("" + Math.abs(number));

        JLabel address = new JLabel("Address");
        address.setBounds(150, 160, 100, 20);
        // Cname.setFont(new Font("Tahoma",Font.PLAIN,24));
        p.add(address);

        tfaddress = new JTextField();
        tfaddress.setBounds(300, 160, 200, 20);
        p.add(tfaddress);

        JLabel state = new JLabel("State");
        state.setBounds(150, 200, 100, 20);
        //
        p.add(state);

        tfstate = new JTextField();
        tfstate.setBounds(300, 200, 200, 20);
        p.add(tfstate);

        JLabel citiy = new JLabel("City ");
        citiy.setBounds(150, 240, 100, 20);

        p.add(citiy);

        tfcity = new JTextField();
        tfcity.setBounds(300, 240, 200, 20);
        p.add(tfcity);

        JLabel mail = new JLabel("Email");
        mail.setBounds(150, 280, 100, 20);
        p.add(mail);

        tfemail = new JTextField();
        tfemail.setBounds(300, 280, 200, 20);
        p.add(tfemail);

        JLabel phone = new JLabel("Phone Number");
        phone.setBounds(150, 320, 100, 20);
        p.add(phone);

        tfphone = new JTextField();
        tfphone.setBounds(300, 320, 200, 20);
        p.add(tfphone);

        Next = new JButton("Next");
        Next.setForeground(Color.WHITE);
        Next.setBackground(new Color(0x495FD0));
        Next.setBounds(210, 390, 100, 25);
        Next.addActionListener(this);
        p.add(Next);

        Cancel = new JButton("Cancel");
        Cancel.setBackground(new Color(0xF3283B));
        Cancel.setForeground(Color.WHITE);
        Cancel.setBounds(350, 390, 100, 25);
        Cancel.addActionListener(this);
        p.add(Cancel);


        ImageIcon i7 = new ImageIcon(ClassLoader.getSystemResource("icon1/newc.jpg"));
        Image i8 = i7.getImage().getScaledInstance(230, 230, Image.SCALE_DEFAULT);
        ImageIcon i9 = new ImageIcon(i8);
        JLabel image = new JLabel(i9);
        image.setSize(250,250);
        image.setLocation(550,50);
        //image.setBounds(550, 2, 200, 8);
        p.add(image);

        setVisible(true);

    }

    public static void main(String[] args) {
        new Demo_6_NewCustomer();

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // 'actionPerformed'")
        if (e.getSource() == Next) {

            String name = tfname.getText();
            String meter = lblmetr.getText();
            String address = tfaddress.getText();
            String City = tfcity.getText();
            String State = tfstate.getText();
            String email = tfemail.getText();
            String phone = tfphone.getText();

            String query1 = "insert into customer values('" + name + "','" + meter + "','" + address + "','" + City
                    + "','" + State + "','" + email + "','" + phone + "')";
            String query2 = "insert into login values('" + meter + "','','" + name + "','','')";

            try {
                Demo_4_Conn c = new Demo_4_Conn();
                c.s.executeUpdate(query1);
                c.s.executeUpdate(query2);

                JOptionPane.showMessageDialog(null, "Customer Details Added Successfully");
                setVisible(false);

                // open new Frame meter Information
                new Demo_7_MeterInfo(meter);

            } catch (Exception ae) {
                ae.printStackTrace();
            }

        } else {
            setVisible(false);
        }
    }

}
