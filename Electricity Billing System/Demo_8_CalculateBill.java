package electricitiy.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.*;

public class Demo_8_CalculateBill extends JFrame implements ActionListener {
    JTextField consumed;
    Choice meternumber, month;
    JButton submit, cancel;
    JLabel lblname;
    JTextField lbladderss;

    Demo_8_CalculateBill() {

        super("Calculate Bill");
        setSize(800, 500);
        setLocation(300, 120);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(173, 216, 230));
        add(panel);

        JLabel headnig = new JLabel("Calculate Electriciy");
        headnig.setBounds(200, 1, 200, 23);
        headnig.setFont(new Font("Tahoma", Font.PLAIN, 23));
        panel.add(headnig);

        JLabel headnig1 = new JLabel("Bill");
        headnig1.setBounds(400, 1, 200, 23);
        headnig1.setFont(new Font("Tahoma", Font.PLAIN, 23));
        panel.add(headnig1);
        //
        JLabel meter = new JLabel("Meter Number");
        meter.setBounds(150, 80, 100, 20);
        panel.add(meter);
        //get meter no
        meternumber = new Choice();
        try {
            Demo_4_Conn c = new Demo_4_Conn();
            ResultSet rs = c.s.executeQuery("select * from customer");
            while (rs.next()) {
                meternumber.add(rs.getString("Meter_No"));

            }

        } catch (Exception e) {
            e.printStackTrace();
            // System.out.println(e);
        }

        meternumber.setBounds(300, 80, 200, 25);
        panel.add(meternumber);

        //
        JLabel name = new JLabel("Name");
        name.setBounds(150, 130, 100, 20);
        panel.add(name);

        lblname = new JLabel("");
        lblname.setBounds(300, 130, 100, 20);
        panel.add(lblname);

        JLabel add = new JLabel("Address");
        add.setBounds(150, 180, 100, 20);
        panel.add(add);

        lbladderss = new JTextField();
        lbladderss.setBounds(300, 180, 200, 25);
        panel.add(lbladderss);

        // try {
        // Demo_4_Conn c = new Demo_4_Conn();
        // ResultSet rs = c.s
        // .executeQuery("select * from customer where Meter_No ='" +
        // meternumber.getSelectedItem() + "'");
        // while (rs.next()) {
        // lblname.setText(rs.getString("Name"));
        // lbladderss.setText(rs.getString("Address"));

        // }

        // } catch (Exception e) {
        // e.printStackTrace();
        // // System.out.println(e);
        // }
        meternumber.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                try {
                    Demo_4_Conn c = new Demo_4_Conn();
                    ResultSet rs = c.s.executeQuery(
                            "select * from customer where Meter_No ='" + meternumber.getSelectedItem() + "'");
                    while (rs.next()) {
                        lblname.setText(rs.getString("Name"));
                        lbladderss.setText(rs.getString("Address"));

                    }

                } catch (Exception ae) {
                    ae.printStackTrace();
                    // System.out.println(e);
                }

            }
        });

        JLabel unit = new JLabel("Unit Cosumed");
        unit.setBounds(150, 230, 100, 20);
        panel.add(unit);

        consumed = new JTextField();
        consumed.setBounds(300, 230, 200, 25);
        panel.add(consumed);

        JLabel Month1 = new JLabel("Month");
        Month1.setBounds(150, 280, 100, 20);
        panel.add(Month1);

        month = new Choice();

        month.add("January");
        month.add("February");
        month.add("March");
        month.add("April");
        month.add("May");
        month.add("June");
        month.add("July");
        month.add("August");
        month.add("September");
        month.add("October");
        month.add("November");
        month.add("December ");
        month.setBounds(300, 280, 200, 25);
        panel.add(month);

        submit = new JButton("Submit");
        submit.setBackground(new Color(41, 118, 211));
        submit.setForeground(Color.WHITE);
        submit.setBounds(250, 330, 100, 25);
        submit.addActionListener(this);
        panel.add(submit);

        cancel = new JButton("Cancel");
        cancel.setBackground(new Color(224, 9, 89));
        cancel.setForeground(Color.WHITE);
        cancel.setBounds(400, 330, 100, 25);
        cancel.addActionListener(this);
        panel.add(cancel);

        setVisible(true);

    }

    public static void main(String[] args) {
        new Demo_8_CalculateBill();

    }

    @Override
    public void actionPerformed(ActionEvent e) {
    
        if (e.getSource() == submit) {
            String meter = meternumber.getSelectedItem();
            String unit = consumed.getText();
            String mon = month.getSelectedItem();

            int totalbill = 0;
            int consumed = Integer.parseInt(unit);
            String query = "select * from tax";

            try {
                Demo_4_Conn c = new Demo_4_Conn();
                ResultSet rs = c.s.executeQuery(query);

                while (rs.next()) {
                    totalbill += consumed * Integer.parseInt(rs.getString("Cost_per_unit"));
                    totalbill += Integer.parseInt(rs.getString("Meter_rent"));
                    totalbill += Integer.parseInt(rs.getString("Service_charge"));
                    totalbill += Integer.parseInt(rs.getString("Service_tax"));
                    totalbill += Integer.parseInt(rs.getString("Swacch_bharat_tax"));
                    totalbill += Integer.parseInt(rs.getString("Fixed_tax"));
                }

            } catch (Exception ae) {
                ae.printStackTrace();

            }
            String query2 = "insert into bill values('" + meter + "','" + mon + "','" + unit + "','" + totalbill
                    + "','Not Paid')";

            try {
                Demo_4_Conn c = new Demo_4_Conn();
                c.s.executeUpdate(query2);
                // c.s.executeUpdate(query2);

                JOptionPane.showMessageDialog(null, "Customer Bill Updated Successfully");
                setVisible(false);

            } catch (Exception ae) {
                ae.printStackTrace();
            }

            
        } else {
            setVisible(false);
        }

    }

}
