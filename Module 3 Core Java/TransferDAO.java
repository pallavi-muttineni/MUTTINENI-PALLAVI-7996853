import java.sql.*;

public class TransferDAO {

    String url = "jdbc:mysql://localhost:3306/college";
    String user = "root";
    String password = "Nhars@235gn";

    public void transferMoney(int fromAccount,
                              int toAccount,
                              double amount) {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    url,
                    user,
                    password);

            // Start Transaction
            con.setAutoCommit(false);

            String debitQuery =
                    "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";

            PreparedStatement debitStmt =
                    con.prepareStatement(debitQuery);

            debitStmt.setDouble(1, amount);
            debitStmt.setInt(2, fromAccount);

            int debitRows =
                    debitStmt.executeUpdate();

            String creditQuery =
                    "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";

            PreparedStatement creditStmt =
                    con.prepareStatement(creditQuery);

            creditStmt.setDouble(1, amount);
            creditStmt.setInt(2, toAccount);

            int creditRows =
                    creditStmt.executeUpdate();

            if (debitRows > 0 && creditRows > 0) {

                con.commit();

                System.out.println(
                        "Transaction Successful!");

            } else {

                con.rollback();

                System.out.println(
                        "Transaction Failed. Rolled Back.");
            }

            con.setAutoCommit(true);

        } catch (Exception e) {

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }
    }
}