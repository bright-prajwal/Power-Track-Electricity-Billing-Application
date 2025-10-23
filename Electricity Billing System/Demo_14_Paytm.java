package electricitiy.billing.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.File;


public class Demo_14_Paytm extends JFrame implements ActionListener {
    String metre;
    JButton back;

    /**
     * @param metre
     */
    Demo_14_Paytm(String metre) {
        this.metre = metre;
       
        JEditorPane j = new JEditorPane();
        setVisible(false);
        try {
           // j.setPage("http://127.0.0.1:5500/paytm-clone-main/index.html");
           String URL ="paytm-clone-main\\index.html";
           File file=new File(URL);
           Desktop.getDesktop().browse(file.toURI());


        } catch (Exception e) {
            // TODO: handle exception
            j.setContentType("text/html");
            j.setText("<html>Could not Load <html>");
        }
        // JScrollPane pane = new JScrollPane(j);
        // add(pane);

        // back = new JButton("Back");
        // back.setBounds(650, 20, 80, 30);
        // back.addActionListener(this);
        // j.add(back);

        // setExtendedState(JFrame.MAXIMIZED_BOTH);
        //setBounds(150, 50, 800, 600);
       // setVisible(true);

    }

    public static void main(String[] args) {
        new Demo_14_Paytm("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method
        // 'actionPerformed'");

        setVisible(false);
        new Demo_13_PayBill(metre);
    }

}
