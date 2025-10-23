package electricitiy.billing.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Demo_10_CustomerDetails extends JFrame implements ActionListener {
    Choice meternumber, Cmonth;
    JTable table;
    JButton Search, print;

    Demo_10_CustomerDetails() {
        super("Customer Details");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        table = new JTable();
        try {
            Demo_4_Conn c = new Demo_4_Conn();
            ResultSet rs = c.s.executeQuery("select * from customer");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            // TODO: handle exception
        }

        JScrollPane sp = new JScrollPane(table);

        add(sp);

        print = new JButton("Print");

        print.addActionListener(this);
        add(print, "South");

        setVisible(true);

    }

    public static void main(String[] args) {
        new Demo_10_CustomerDetails();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            table.print();

        } catch (Exception ae) {
            // TODO: handle exception
            ae.printStackTrace();
        }

    }
}
