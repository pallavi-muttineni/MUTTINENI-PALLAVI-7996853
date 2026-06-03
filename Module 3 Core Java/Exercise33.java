public class Exercise33 {

    public static void main(String[] args) {

        TransferDAO dao = new TransferDAO();

        dao.transferMoney(
                101,
                102,
                1000);
    }
}