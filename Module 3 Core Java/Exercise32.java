public class Exercise32 {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        dao.insertStudent(4, "David", 23);

        dao.updateStudent(4, "David Kumar", 24);
    }
}