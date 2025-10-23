package electricitiy.billing.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Demo_9_DepositDetails extends JFrame implements ActionListener {
    Choice meternumber, Cmonth;
    JTable table;
    JButton Search, print;

    Demo_9_DepositDetails() {

        super("Deposit Details");
        setSize(800, 600);
        setLocation(330, 50);
        // setVisible(true);

        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel lblmeter = new JLabel("Search By Meter Number");
        lblmeter.setBounds(20, 20, 150, 20);
        add(lblmeter);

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

        meternumber.setBounds(180, 20, 200, 25);
        add(meternumber);

        JLabel lblmonth = new JLabel("Search By Month");
        lblmonth.setBounds(420, 20, 100, 20);
        add(lblmonth);

        Cmonth = new Choice();
        Cmonth.add("January");
        Cmonth.add("February");
        Cmonth.add("March");
        Cmonth.add("April");
        Cmonth.add("May");
        Cmonth.add("June");
        Cmonth.add("July");
        Cmonth.add("August");
        Cmonth.add("September");
        Cmonth.add("October");
        Cmonth.add("November");
        Cmonth.add("December ");

        Cmonth.setBounds(540, 20, 150, 25);
        add(Cmonth);

        table = new JTable();
        try {
            Demo_4_Conn c = new Demo_4_Conn();
            ResultSet rs = c.s.executeQuery("select * from bill");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            // TODO: handle exception
        }

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(0, 100, 800, 600);
        add(sp);

        Search = new JButton("Serach");
        Search.setBounds(20, 70, 80, 20);
        Search.addActionListener(this);
        add(Search);

        print = new JButton("Print");
        print.setBounds(110, 70, 80, 20);
        print.addActionListener(this);
        add(print);

        setVisible(true);

    }

    public static void main(String[] args) {
        new Demo_9_DepositDetails();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Search) {
            String query = "select * from bill where Meter_no ='" + meternumber.getSelectedItem() + "'and Month ='"
                    + Cmonth.getSelectedItem() + "'";
            try {
                Demo_4_Conn c = new Demo_4_Conn();
                ResultSet rs = c.s.executeQuery(query);

                table.setModel(DbUtils.resultSetToTableModel(rs));

            } catch (Exception ae) {
                // TODO: handle exception
                ae.printStackTrace();
            }

        } else {
            try {
                table.print();

            } catch (Exception ae) {
                // TODO: handle exception
                ae.printStackTrace();
            }

        }
    }

}
