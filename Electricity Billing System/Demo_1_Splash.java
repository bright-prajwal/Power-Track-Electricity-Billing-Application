package electricitiy.billing.system;

import javax.swing.*;

import java.awt.*;

public class Demo_1_Splash extends JFrame implements Runnable {
    Thread t;

    Demo_1_Splash() {

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/k.jpg"));
        Image i2 = i1.getImage().getScaledInstance(730, 550, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);
        setVisible(true);

        int x = 1;

        for (int i = 2; i < 560; i += 4, x += 1) {
            setSize(i + x, i);
            setLocation(646 - ((i + x) / 2), 300 - (i / 2));

            try {
                Thread.sleep(5);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        t = new Thread(this);
        t.start();

        setVisible(true);
    }

    public void run() {
        try {
            Thread.sleep(7000);
            setVisible(false);
            new Demo_2_Login2();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
          new Demo_1_Splash();
    }
}
