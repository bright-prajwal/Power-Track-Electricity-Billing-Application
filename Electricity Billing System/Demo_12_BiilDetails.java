package electricitiy.billing.system;

import java.awt.*;
import java.sql.ResultSet;

import javax.swing.*;


import net.proteanit.sql.*;;

public class Demo_12_BiilDetails extends JFrame {
    
    Demo_12_BiilDetails(String metre) {
        super("Bill Details");
        setBounds(400, 150, 700, 450);
       
        getContentPane().setBackground(Color.WHITE);

        JTable table = new JTable();
        try {
            Demo_4_Conn c = new Demo_4_Conn();
            String query = "select * from bill where Meter_No ='" + metre + "'";
            ResultSet rs = c.s.executeQuery(query);

            table.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(0, 0, 700, 650);
        add(sp);

        setVisible(true);

    }

    public static void main(String[] args) {
        new Demo_12_BiilDetails("");

    }

}
