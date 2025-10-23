package electricitiy.billing.system;


import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class Demo_17_UpdateInformation extends JFrame implements ActionListener{

    JTextField tfaddress, tfstate, tfcity, tfemail, tfphone;
    JButton update, cancel;
    String metre;
    //JLabel fname;
    Demo_17_UpdateInformation(String metre) {
        super("UpdateInformation");
        this.metre = metre;
        setBounds(130, 100, 1050, 500);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("UPDATE CUSTOMER INFORMATION");
        heading.setBounds(110, 0, 400, 30);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 20));
        add(heading);
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(30, 70, 100, 20);
        add(lblname);
        
         JLabel fname = new JLabel("");
        fname.setBounds(230, 70, 200, 20);
        add(fname);
        // fname = new JTextField();
        // fname.setBounds(230, 70, 200, 20);
        // add(fname);
        
        JLabel lblmeternumber = new JLabel("Meter Number");
        lblmeternumber.setBounds(30, 110, 100, 20);
        add(lblmeternumber);
        
        JLabel meternumber = new JLabel("");
        meternumber.setBounds(230, 110, 200, 20);
        add(meternumber);
        
        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(30, 150, 100, 20);
        add(lbladdress);
        
        tfaddress = new JTextField();
        tfaddress.setBounds(230, 150, 200, 20);
        add(tfaddress);
        
        JLabel lblcity = new JLabel("City");
        lblcity.setBounds(30, 190, 100, 20);
        add(lblcity);
        
        tfcity = new JTextField();
        tfcity.setBounds(230, 190, 200, 20);
        add(tfcity);
        
        JLabel lblstate = new JLabel("State");
        lblstate.setBounds(30, 230, 100, 20);
        add(lblstate);
        
        tfstate = new JTextField();
        tfstate.setBounds(230, 230, 200, 20);
        add(tfstate);
        
        JLabel lblemail = new JLabel("Email");
        lblemail.setBounds(30, 270, 100, 20);
        add(lblemail);
        
        tfemail = new JTextField();
        tfemail.setBounds(230, 270, 200, 20);
        add(tfemail);
        
        JLabel lblphone = new JLabel("Phone");
        lblphone.setBounds(30, 310, 100, 20);
        add(lblphone);
        
        tfphone = new JTextField();
        tfphone.setBounds(230, 310, 200, 20);
        add(tfphone);
        try {

            Demo_4_Conn c = new Demo_4_Conn();
            ResultSet rs = c.s.executeQuery("select * from customer where Meter_No ='" + metre + "'");

            while (rs.next()) {
                fname.setText(rs.getString("Name"));
                meternumber.setText(rs.getString("Meter_No"));
                tfaddress.setText(rs.getString("Address"));
                tfcity.setText(rs.getString("City"));
                tfstate.setText(rs.getString("State"));
                tfemail.setText(rs.getString("Email"));
                tfphone.setText(rs.getString("Phone_No"));

            }

        } catch (Exception e) {
            // TODO: handle exception
        }
        
        // try {
        //     Demo_4_Conn c = new Demo_4_Conn();
        //     ResultSet rs = c.s.executeQuery("select * from customer where Meter_No = '"+metre+"'");
        //     while(rs.next()) {
        //         name.setText(rs.getString("Name"));
        //         tfaddress.setText(rs.getString("Address"));
        //         tfcity.setText(rs.getString("City"));
        //         tfstate.setText(rs.getString("State"));
        //         tfemail.setText(rs.getString("Email"));
        //         tfphone.setText(rs.getString("Phone_No"));
        //         meternumber.setText(rs.getString("Meter_No"));
        //     }
        // } catch (Exception e) {
        //     e.printStackTrace();
        // }
        
        update = new JButton("Update");
        update.setBackground(new Color(224, 9, 89));
        update.setForeground(new Color(255, 255, 255));
        update.setBounds(140, 360, 100, 25);
        add(update);
        update.addActionListener(this);
        
        cancel = new JButton("Cancel");
        cancel.setBackground(new Color(14, 11, 63));
        cancel.setForeground(new Color(255, 255, 255));
        cancel.setBounds(330, 360, 100, 25);
        add(cancel);
        cancel.addActionListener(this);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon1/update.jpg"));
        Image i2 = i1.getImage().getScaledInstance(400, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(550, 30, 500, 400);
        add(image);
        
        
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == update) {
            //String name=fname.getText();
            String address = tfaddress.getText();
            String city = tfcity.getText();
            String state = tfstate.getText();
            String email = tfemail.getText();
            String phone = tfphone.getText();
            
            try {
                Demo_4_Conn c = new Demo_4_Conn();
                c.s.executeUpdate("update customer set Address = '"+address+"', City = '"+city+"', State = '"+state+"', Email = '"+email+"', Phone_No = '"+phone+"' where Meter_No = '"+metre+"'");

                JOptionPane.showMessageDialog(null, "User Information Updated Successfully");
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Demo_17_UpdateInformation("");
    }
}