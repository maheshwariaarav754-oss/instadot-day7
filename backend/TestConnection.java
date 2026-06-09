public class TestConnection {

    public static void main(String[] args) {

        DBConnection.getDatabase();

        System.out.println(
                " Successful MongoDB Database Connection"
        );
    }
}
