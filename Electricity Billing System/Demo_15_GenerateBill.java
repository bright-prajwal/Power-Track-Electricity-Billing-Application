package electricitiy.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Demo_15_GenerateBill extends JFrame implements ActionListener {

    String meter;
    JButton bill;
    Choice cmonth;
    JTextArea area;

    Demo_15_GenerateBill(String meter) {
        this.meter = meter;

        // setSize(500, 700);
        // setLocation(550, 10);
        setExtendedState(JFrame.MAXIMIZED_BOTH);


        setLayout(new BorderLayout());

        JPanel panel = new JPanel();

        JLabel heading = new JLabel("Generate Bill");
        JLabel meternumber = new JLabel(meter);

        cmonth = new Choice();

        cmonth.add("January");
        cmonth.add("February");
        cmonth.add("March");
        cmonth.add("April");
        cmonth.add("May");
        cmonth.add("June");
        cmonth.add("July");
        cmonth.add("August");
        cmonth.add("September");
        cmonth.add("October");
        cmonth.add("November");
        cmonth.add("December");

        area = new JTextArea(50, 15);
        area.setText(
                "\n\n\t\t\t\t--------Click on the---------\n\t \t\t\tGenerate Bill Button to get\n\t\t\t\tthe bill of the Selected Month");
        area.setFont(new Font("Senserif", Font.ITALIC, 18));

        JScrollPane pane = new JScrollPane(area);

        bill = new JButton("Generate Bill");
        bill.addActionListener(this);

        panel.add(heading);
        panel.add(meternumber);
        panel.add(cmonth);
        add(panel, "North");

        add(pane, "Center");
        add(bill, "South");

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        try {
            Demo_4_Conn c = new Demo_4_Conn();

            String month = cmonth.getSelectedItem();

            area.setText("\t\t\t\tReliance Power Limited\n\t\t\tELECTRICITY BILL GENERATED FOR THE MONTH\n\t\t\t\tOF " + month
                    + ", 2024\n\n\n");

            ResultSet rs = c.s.executeQuery("select * from customer where Meter_No = '" + meter + "'");

            if (rs.next()) {
                area.append("\n\t\t\t\tCustomer Name: \t" + rs.getString("Name"));
                area.append("\n\t\t\t\tMeter Number:  \t" + rs.getString("Meter_No"));
                area.append("\n\t\t\t\tAddress:       \t" + rs.getString("Address"));
                area.append("\n\t\t\t\tCity :         \t\t" + rs.getString("City"));
                area.append("\n\t\t\t\tState :        \t" + rs.getString("State"));
                area.append("\n\t\t\t\tEmail :        \t" + rs.getString("Email"));
                area.append("\n\t\t\t\tPhone :        \t" + rs.getString("Phone_No"));
                area.append("\n\t\t\t\t---------------------------------------------------");
                area.append("\n");
            }

            rs = c.s.executeQuery("select * from meter_info where Meter_No = '" + meter + "'");

            if (rs.next()) {
                area.append("\n\t\t\t\tMeter Location: \t" + rs.getString("Meter_location"));
                area.append("\n\t\t\t\tMeter Type:     \t" + rs.getString("Meter_Type"));
                area.append("\n\t\t\t\tPhase Code:     \t" + rs.getString("Phase_code"));
                area.append("\n\t\t\t\tBill Type:      \t" + rs.getString("Bill_Type"));
                area.append("\n\t\t\t\tDays:            \t" + rs.getString("Days"));
                area.append("\n\t\t\t\t---------------------------------------------------");
                area.append("\n");
            }

            rs = c.s.executeQuery("select * from tax");

            if (rs.next()) {
                area.append("\n");
                area.append("\n\t\t\t\tCost Per Unit:      \t"+ rs.getString("Cost_per_unit"));
                area.append("\n\t\t\t\tMeter Rent:         \t"+ rs.getString("Meter_rent"));
                area.append("\n\t\t\t\tService Charge:     \t"+ rs.getString("Service_charge"));
                area.append("\n\t\t\t\tService Tax:        \t"+ rs.getString("Service_tax"));
                area.append("\n\t\t\t\tSwacch Bharat Cess: \t"+ rs.getString("Swacch_bharat_tax"));
                area.append("\n\t\t\t\tFixed Tax:           \t" + rs.getString("Fixed_tax"));
                area.append("\n");
            }

            rs = c.s.executeQuery("select * from bill where Meter_no = '" + meter + "' and Month='" + month + "'");

            if (rs.next()) {
                area.append("\n");
                area.append("\n\t\t\t\tCurrent Month:  \t" + rs.getString("Month"));
                area.append("\n\t\t\t\tUnits Consumed: \t" + rs.getString("Unit"));
                area.append("\n\t\t\t\tTotal Charges:  \t" + rs.getString("Total_bill"));
                area.append("\n\t\t\t\t-------------------------------------------------------");
            
                area.append("\n  \n\t\t\t\t Total Payable:  \t" + rs.getString("Total_bill"));
                area.append("\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Demo_15_GenerateBill("");
    }
}