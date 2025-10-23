package electricitiy.billing.system;

import java.sql.*;

public class Demo_4_Conn {
    Connection c;
    Statement s;

    Demo_4_Conn() {
        // Class.forName("com.mysql.cj.jdbc.Driver");
        try {
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/ebs", "root", "----------");
            s = c.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}