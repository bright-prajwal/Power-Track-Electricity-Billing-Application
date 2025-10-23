package electricitiy.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class Demo_13_PayBill extends JFrame implements ActionListener {
    Choice month;
    JButton pay, back;
    String metre;

    Demo_13_PayBill(String metre) {
        super("Pay Bill");
        this.metre=metre;
        setLayout(null);
        setBounds(250, 50, 900, 600);

        JLabel heading = new JLabel("Electicity Bill");
        heading.setFont(new Font("Tahom", Font.BOLD, 24));
        heading.setBounds(120, 5, 400, 30);
        add(heading);

        JLabel lblmeter_no = new JLabel("Meter No");
        lblmeter_no.setBounds(35, 80, 200, 20);
        add(lblmeter_no);

        JLabel meter_no = new JLabel("");
        meter_no.setBounds(300, 80, 200, 20);
        add(meter_no);

        JLabel lblname = new JLabel("Name");
        lblname.setBounds(35, 130, 200, 20);
        add(lblname);

        JLabel name = new JLabel("");
        name.setBounds(300, 130, 200, 20);
        add(name);

        JLabel lblmonth = new JLabel("Month");
        lblmonth.setBounds(35, 180, 200, 20);
        add(lblmonth);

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
        month.setBounds(300, 180, 150, 25);
        add(month);

        JLabel lblunit = new JLabel("Unit");
        lblunit.setBounds(35, 230, 200, 20);
        add(lblunit);

        JLabel unit = new JLabel("");
        unit.setBounds(300, 230, 200, 20);
        add(unit);

        JLabel lblTotalBill = new JLabel("Total Bill");
        lblTotalBill.setBounds(35, 280, 200, 20);
        add(lblTotalBill);

        JLabel Toatal_Bill = new JLabel("");
        Toatal_Bill.setBounds(300, 280, 200, 20);
        add(Toatal_Bill);

        JLabel lblstatus = new JLabel("Status");
        lblstatus.setBounds(35, 330, 200, 20);
        add(lblstatus);

        JLabel status = new JLabel("");
        status.setForeground(new Color(224, 9, 89));
        status.setBounds(300, 330, 200, 20);
        add(status);

        try {
            Demo_4_Conn c = new Demo_4_Conn();
            ResultSet rs = c.s.executeQuery("select * from customer where Meter_No ='" + metre + "'");
            while (rs.next()) {
                meter_no.setText(metre);
                name.setText(rs.getString("Name"));

            }

            rs = c.s.executeQuery("select * from bill where Meter_No ='" + metre + "' AND Month = 'January'");
            while (rs.next()) {
                unit.setText(rs.getString("Unit"));
                Toatal_Bill.setText(rs.getString("Total_bill"));
                status.setText(rs.getString("Status"));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        month.addItemListener(new ItemListener() {

            public void itemStateChanged(ItemEvent ae) {
                try {
                    Demo_4_Conn c = new Demo_4_Conn();

                    ResultSet rs = c.s
                            .executeQuery("select * from bill where Meter_No ='" + metre + "' AND Month = '"
                                    + month.getSelectedItem() + "'");
                    while (rs.next()) {
                        unit.setText(rs.getString("Unit"));
                        Toatal_Bill.setText(rs.getString("Total_bill"));
                        status.setText(rs.getString("Status"));

                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }

            }

        });

        pay = new JButton("Pay");
        pay.addActionListener(this);
        pay.setForeground(new Color(255, 255, 255));
        pay.setBackground(new Color(91, 127, 222));
        pay.setBounds(75, 380, 113, 25);
        pay.addActionListener(this);
        add(pay);

        back = new JButton("Back");
        back.addActionListener(this);
        back.setForeground(new Color(255, 255, 255, 255));
        back.setBackground(new Color(224, 9, 89));
        back.setBounds(200, 380, 113, 25);
        back.addActionListener(this);
        add(back);


        getContentPane().setBackground(new Color(0xFFFFFF));

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bill.png"));
        Image i2 = i1.getImage().getScaledInstance(600, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(500, 150, 300, 300);
        add(image);




        setVisible(true);

    }

    public static void main(String[] args) {
        new Demo_13_PayBill("");

    }

    @Override
    public void actionPerformed(ActionEvent e) {
    if(e.getSource()==pay){
        try {
            Demo_4_Conn c=new Demo_4_Conn();
            c.s.executeUpdate("Update bill set Status ='Paid' where Meter_no='"+metre+"' AND Month ='"+month.getSelectedItem()+"'");
            
        } catch (Exception ae) {
            // TODO: handle exception
            ae.printStackTrace();

        }
        setVisible(false);
        new Demo_14_Paytm(metre);

    }else{
        setVisible(false);
    }

    }
}