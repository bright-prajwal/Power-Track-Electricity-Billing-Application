package electricitiy.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Demo_5_Project extends JFrame implements ActionListener {

    String atype;
    String metre;

    Demo_5_Project(String atype, String metre) {

        super("Home Page");

        this.atype = atype;
        this.metre = metre;

        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setSize(1024, 526);
        ImageIcon background_image = new ImageIcon("icon/istockphoto1.jpg");
        Image img = background_image.getImage();

        Image temp = img.getScaledInstance(1400, 650, Image.SCALE_SMOOTH);
        background_image = new ImageIcon(temp);
        JLabel background = new JLabel("", background_image, JLabel.CENTER);
        background.setBounds(0, 0, 1400, 650);
        add(background);

        // Cerate Menu Bar
        JMenuBar mb = new JMenuBar();
        setJMenuBar(mb);

        // 1 Menu
        JMenu master = new JMenu("Master");
        master.setForeground(Color.red);
        master.setFont(new Font("Segoe UI", 0, 18));

        JMenuItem newCustomer = new JMenuItem("New Customer");
        newCustomer.setFont(new Font("Segoe UI", 0, 14));
        newCustomer.setBackground(Color.white);
        newCustomer.addActionListener(this);
        master.add(newCustomer);

        JMenuItem Customerdetails = new JMenuItem("Customer Details");
        Customerdetails.setFont(new Font("Segoe UI", 0, 14));
        Customerdetails.setBackground(Color.white);
        Customerdetails.addActionListener(this);
        master.add(Customerdetails);

        JMenuItem Depositdetails = new JMenuItem("Deposit Details");
        Depositdetails.setFont(new Font("Segoe UI", 0, 14));
        Depositdetails.setBackground(Color.white);
        Depositdetails.addActionListener(this);
        master.add(Depositdetails);

        JMenuItem ClculateBill = new JMenuItem("Calculates Bill");
        ClculateBill.setFont(new Font("Segoe UI", 0, 14));
        ClculateBill.setBackground(Color.white);
        ClculateBill.addActionListener(this);
        master.add(ClculateBill);

        JMenuItem DeleteCus = new JMenuItem("Delete Customer");
        DeleteCus.setFont(new Font("Segoe UI", 0, 14));
        DeleteCus.setBackground(Color.white);
        DeleteCus.addActionListener(this);
        master.add(DeleteCus);

        // 2 Menu
        JMenu info = new JMenu("Information");
        info.setForeground(Color.RED);
        info.setFont(new Font("Segoe UI", 0, 18));

        JMenuItem UpdateInformation = new JMenuItem("Update Information");
        UpdateInformation.setBackground(Color.white);
        UpdateInformation.setFont(new Font("Segoe UI", 0, 14));
        UpdateInformation.addActionListener(this);

        info.add(UpdateInformation);

        JMenuItem ViewInformation = new JMenuItem("View Information");
        ViewInformation.setBackground(Color.white);
        ViewInformation.setFont(new Font("Segoe UI", 0, 14));
        ViewInformation.addActionListener(this);
        info.add(ViewInformation);

        // 3 Menu
        JMenu usre = new JMenu("User");
        usre.setForeground(Color.BLUE);
        usre.setFont(new Font("Segoe UI", 0, 18));

        JMenuItem PayBill = new JMenuItem("Pay Bill");
        PayBill.setBackground(Color.white);
        PayBill.setFont(new Font("Segoe UI", 0, 14));
        PayBill.addActionListener(this);
        usre.add(PayBill);

        JMenuItem BillDetatils = new JMenuItem("Bill Details");
        BillDetatils.setBackground(Color.white);
        BillDetatils.setFont(new Font("Segoe UI", 0, 14));
        BillDetatils.addActionListener(this);
        usre.add(BillDetatils);

        // 4 Menu
        JMenu Report = new JMenu("Report");
        Report.setForeground(Color.RED);
        Report.setFont(new Font("Segoe UI", 0, 18));

        JMenuItem generateBill = new JMenuItem("Generate Bill");
        generateBill.setBackground(Color.white);
        generateBill.addActionListener(this);
        generateBill.setFont(new Font("Segoe UI", 0, 14));
        Report.add(generateBill);

        // 5 Menu
        JMenu utility = new JMenu("Utility");
        utility.setForeground(Color.blue);
        utility.setFont(new Font("Segoe UI", 0, 18));
        //mb.add(utility);

        JMenuItem notepad = new JMenuItem("Notepad");
        notepad.setBackground(Color.white);
        notepad.setFont(new Font("Segoe UI", 0, 14));
        notepad.addActionListener(this);
        utility.add(notepad);

        JMenuItem cal = new JMenuItem("Calculator");
        cal.setBackground(Color.white);
        cal.setFont(new Font("Segoe UI", 0, 14));
        cal.addActionListener(this);
        utility.add(cal);


        JMenu logout = new JMenu("Logout");
        logout.setForeground(Color.RED);
        logout.setFont(new Font("Segoe UI", 0, 18));

        JMenuItem log=new JMenuItem("Logout");
        log.setBackground(Color.WHITE);
        log.setFont(new Font("Segoe UI", 0, 20));
        log.addActionListener(this);
        logout.add(log);

        JMenu Exit = new JMenu("Exit");
        Exit.setForeground(Color.BLUE);
        Exit.setFont(new Font("Segoe UI", 0, 18));

        JMenuItem Ex=new JMenuItem("Exit");
        Ex.setBackground(Color.WHITE);
        Ex.setFont(new Font("Segoe UI", 0, 20));
        Ex.addActionListener(this);
        Exit.add(Ex);

        if (atype.equals("Admin")) {
            mb.add(master);
        } else {
            mb.add(info);
            mb.add(usre);
            mb.add(Report);
        }
        mb.add(utility);
        
        mb.add(logout);
        mb.add(Exit);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Demo_5_Project("", "");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String msg = e.getActionCommand();
        if (msg.equals("New Customer")) {
            new Demo_6_NewCustomer();

        } else if (msg.equals("Customer Details")) {
            new Demo_10_CustomerDetails();

        } else if (msg.equals("Deposit Details")) {
            new Demo_9_DepositDetails();

        } else if (msg.equals("Calculates Bill")) {
            new Demo_8_CalculateBill();

        } else if (msg.equals("Delete Customer")) {
            new Demo_16_DeleteCustomer("");

        } else if (msg.equals("View Information")) {
            new Demo_11_ViewInfromation(metre);

        } else if (msg.equals("Update Information")) {
            new Demo_17_UpdateInformation(metre);

        } else if (msg.equals("Bill Details")) {
            new Demo_12_BiilDetails(metre);

        } else if (msg.equals("Pay Bill")) {
            new Demo_13_PayBill(metre);
        }

        else if (msg.equals("Notepad")) {
            try {
                Runtime.getRuntime().exec("notepad.exe");

            } catch (Exception ae) {
                ae.printStackTrace();
            }

        }
        else if (msg.equals("Calculator")) {
            try {
                Runtime.getRuntime().exec("calc.exe");

            } catch (Exception ae) {
                ae.printStackTrace();
            }
        } else if (msg.equals("Generate Bill")) {
            new Demo_15_GenerateBill(metre);
        }
        else if(msg.equals("Exit")){
            setVisible(false);
            
        } else if(msg.equals("Logout")){
            setVisible(false);
            new Demo_2_Login2();
            
        }
    }

}
