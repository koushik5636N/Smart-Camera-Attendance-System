package dao;

import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.Connection;
import javax.swing.JOptionPane;

public class tabels {

    public static void main(String[] args) {
        Connection con = null;
        Statement st = null;
        try {
            con = ConnectionProvider.getCon();  // Get connection from provider
            
            if (con == null) {
                throw new Exception("Failed to establish a database connection.");
            }
            
            st = con.createStatement();
           
            // Check if 'userdetails' table exists; if not, create it
            if (!tableExists(st, "userdetails")) {
                st.executeUpdate("CREATE TABLE userdetails (" +
                                 "id INT AUTO_INCREMENT PRIMARY KEY, " +
                                 "name VARCHAR(255) NOT NULL, " +
                                 "gender VARCHAR(50) NOT NULL, " +
                                 "email VARCHAR(255) NOT NULL, " +
                                 "contact VARCHAR(20) NOT NULL, " +
                                 "address VARCHAR(500), " +
                                 "state VARCHAR(100), " +
                                 "country VARCHAR(100), " +
                                 "uniqueredid VARCHAR(100) NOT NULL, " +
                                 "imagename VARCHAR(100));");
            }
            
            // Check if 'userattendance' table exists; if not, create it
            if (!tableExists(st, "userattendance")) {
                st.executeUpdate("CREATE TABLE userattendance (" +
                                 "userid INT NOT NULL, " +
                                 "date DATE NOT NULL, " +
                                 "checkin DATETIME, " +
                                 "checkout DATETIME, " +
                                 "workduration VARCHAR(100), " +
                                 "FOREIGN KEY (userid) REFERENCES userdetails(id) ON DELETE CASCADE);");
            }
            
            JOptionPane.showMessageDialog(null, "Tables Checked/Created Successfully");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
            ex.printStackTrace();
        } finally {
            try {
                if (st != null) {
                    st.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    // Checks if a specified table exists in the database
    private static boolean tableExists(Statement st, String tableName) throws Exception {
        ResultSet resultSet = st.executeQuery("SHOW TABLES LIKE '" + tableName + "'");
        return resultSet.next();
    }
}
