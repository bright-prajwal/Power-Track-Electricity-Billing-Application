package electricitiy.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Demo_7_MeterInfo extends JFrame implements ActionListener {

    JTextField tfname, tfaddress, tfstate, tfcity, tfemail, tfphone;
    JLabel lblmetr;
    Choice meterlocation, metertype, phasecode, billtype;
    JButton Submit;
    String meternumber;

    Demo_7_MeterInfo(String meternumber) {

        super("Meter Information");
        this.meternumber = meternumber;
        setSize(700, 550);
        setLocation(350, 100);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(204, 255, 245, 255));
        add(panel);

        JLabel info = new JLabel("Meter Information");
        info.setBounds(250, 1, 200, 25);
        info.setFont(new Font("Tahoma", Font.PLAIN, 24));
        panel.add(info);

        JLabel meter1 = new JLabel("Meter Number");
        meter1.setBounds(150, 80, 100, 20);
        panel.add(meter1);

        lblmetr = new JLabel(meternumber);
        lblmetr.setBounds(300, 80, 200, 20);
        panel.add(lblmetr);

        JLabel LBL = new JLabel("Meter Location");
        LBL.setBounds(150, 120, 100, 20);
        panel.add(LBL);

        meterlocation = new Choice();
        meterlocation.add("Out Side");
        meterlocation.add("In Side");
        meterlocation.setBounds(300, 120, 200, 25);
        panel.add(meterlocation);

        JLabel LBL1 = new JLabel("Meter Type");
        LBL1.setBounds(150, 180, 100, 20);
        panel.add(LBL1);

        metertype = new Choice();
        metertype.add("Electric Meter");
        metertype.add("Solar Meter");
        metertype.add("Smart Meter");
        metertype.setBounds(300, 180, 200, 25);
        panel.add(metertype);

        JLabel LBL2 = new JLabel("Phase Code");
        LBL2.setBounds(150, 230, 100, 20);
        panel.add(LBL2);

        phasecode = new Choice();
        phasecode.add("011");
        phasecode.add("022");
        phasecode.add("033");
        phasecode.add("044");
        phasecode.add("055");
        phasecode.add("066");
        phasecode.add("077");
        phasecode.add("088");
        phasecode.add("099");
        phasecode.setBounds(300, 230, 200, 25);
        panel.add(phasecode);

        JLabel LBL3 = new JLabel("Phase Code");
        LBL3.setBounds(150, 280, 100, 20);
        panel.add(LBL3);

        billtype = new Choice();
        billtype.add("Normal");
        billtype.add("Industial");
        billtype.setBounds(300, 280, 200, 25);
        panel.add(billtype);

        JLabel LBL4 = new JLabel("Days");
        LBL4.setBounds(150, 350, 100, 20);
        panel.add(LBL4);

        JLabel LBL5 = new JLabel("30 Days");
        LBL5.setBounds(300, 350, 100, 20);
        panel.add(LBL5);

        JLabel LBL6 = new JLabel("Note");
        LBL6.setBounds(150, 400, 100, 20);
        panel.add(LBL6);

        JLabel LBL7 = new JLabel("By default bill is calculated for 30 only");
        LBL7.setBounds(300, 400, 100, 20);
        panel.add(LBL7);

        Submit = new JButton("Submit");
        Submit.setBounds(300, 450, 100, 25);
        Submit.setBackground(new Color(41, 118, 211));
        Submit.setForeground(Color.WHITE);
        Submit.addActionListener(this);
        panel.add(Submit);

        setVisible(true);

    }

    public static void main(String[] args) {
        new Demo_7_MeterInfo("");

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method
        // 'actionPerformed'");
        if (e.getSource() == Submit) {

            String meter = meternumber;
            String location = meterlocation.getSelectedItem();
            String mtype = metertype.getSelectedItem();
            String code = phasecode.getSelectedItem();
            String typebill = billtype.getSelectedItem();
            String days = "30";

            String query = "insert into meter_info values('" + meter + "','" + location + "','" + mtype + "','" + code
                    + "','" + typebill + "','" + days + "')";
            // String query2 = "insert into login values('" + meter + "','','" + name +
            // "','','')";

            try {
                Demo_4_Conn c = new Demo_4_Conn();
                c.s.execute(query);
                // c.s.executeUpdate(query2);

                JOptionPane.showMessageDialog(null, "Metre Information added Successfully");
                setVisible(false);

                // NEW

            } catch (Exception ae) {
                ae.printStackTrace();
            }

        } else {
            setVisible(false);
        }
    }

}
