import java.sql.*;

public class connector {
    // XAMPP default settings: root user with no password
    private static final String URL = "jdbc:mysql://localhost:3306/petshop";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Optional for JDBC 4.0+, but good for explicit loading
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Successfully connected to XAMPP MySQL database!");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found in classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("⠀⠀⠀⠀⡏⠀⢀⣾⣏⠀⠀⠀⠀⠀⠈⣹⣷⣶⣯⠁⠀⠀⠀⠀⠀⣶⣶⣕⠈⠹⣎⢳⡾⠇⠀⠀⠀\n" + "⠀⠀⠀⠀⠃⠘⢸⣿⣟⢀⣴⣶⣾⣿⣾⣿⣿⣿⣿⣿⣿⣿⣶⣦⡲⣿⣿⣿⡇⠀⢻⣦⣀⠇⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⠀⣼⣿⣼⣷⡹⠟⠛⠻⣿⣿⣿⣿⣿⣿⠟⠉⠻⣿⣷⡽⣿⣿⣿⠀⠀⠉⠛⠃⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⡇⡴⠶⣦⠘⣿⣿⣷⡿⠇⣶⠟⣶⡈⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⢀⢿⣿⣿⣿⣿⡆⠳⣤⡿⠀⣯⠿⢿⡷⠀⠙⠦⠾⠁⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⢨⣼⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣾⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⡿⣵⣿⡿⠟⢛⣩⣀⡀⠓⠀⠀⠀⢠⣤⠀⠴⠄⢀⣬⣛⠿⣿⣿⣿⣿⠧⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⣿⣿⡿⣡⣶⣿⣿⣿⣿⣷⣤⣀⠀⢀⣀⣀⣀⣾⣿⣿⣷⣷⡌⢻⣿⣏⢧⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⣿⡿⣰⣏⣹⣋⣻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣻⣿⡙⣟⣹⡜⣿⣏⣯⠆⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⣿⢥⣿⡿⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠟⣿⣿⣹⣿⡎⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⢿⡸⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⢃⠿⠁⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⠃⢿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⡟⠠⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢠⡌⠻⠿⢺⣿⣯⣛⢿⣿⡿⣿⣯⡿⣿⣿⣟⣿⣿⣟⣟⡰⣰⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⢸⡀⠈⠂⠀⠀⠀⠉⠉⠙⠛⠛⠙⠛⠛⠉⠉⠈⠉⠉⠉⠀⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⢸⠂⠀⠀⢀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡀⡼⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⠀⠀⠀⢸⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⢣⢇⣿⡆⠀⠀⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⢸⠅⠀⠀⣸⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⢰⡷⠸⢹⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⠂⠀⠀⣿⢸⡄⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⣸⠃⡁⢸⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀!");
            e.printStackTrace();
        }
        return connection;
    }

    public static void main(String[] args) {
        getConnection();
        function1();
        function2();
        function3();
        function4();
        }

    private static void function1() {
        try {
            String query1 = "SELECT * FROM Pet";
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement statement = conn.createStatement();
            ResultSet rs = statement.executeQuery(query1);
            while(rs.next()){
                int PetId = rs.getInt("PetID");
                String PetName = rs.getString("PetName");
                String PetSpecies = rs.getString("PetSpecies");
                boolean PetInStore = rs.getBoolean("PetInStore");
                int LocationID = rs.getInt("LocationID");
                int CustomerID = rs.getInt("CustomerID");
                System.out.println(PetId+" "+PetName+" "+PetSpecies+" "+PetInStore+" "+LocationID+" "+CustomerID);
            }
        } catch (SQLException e) {
            System.out.println("⠀⠀⠀⠀⡏⠀⢀⣾⣏⠀⠀⠀⠀⠀⠈⣹⣷⣶⣯⠁⠀⠀⠀⠀⠀⣶⣶⣕⠈⠹⣎⢳⡾⠇⠀⠀⠀\n" + "⠀⠀⠀⠀⠃⠘⢸⣿⣟⢀⣴⣶⣾⣿⣾⣿⣿⣿⣿⣿⣿⣿⣶⣦⡲⣿⣿⣿⡇⠀⢻⣦⣀⠇⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⠀⣼⣿⣼⣷⡹⠟⠛⠻⣿⣿⣿⣿⣿⣿⠟⠉⠻⣿⣷⡽⣿⣿⣿⠀⠀⠉⠛⠃⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⡇⡴⠶⣦⠘⣿⣿⣷⡿⠇⣶⠟⣶⡈⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⢀⢿⣿⣿⣿⣿⡆⠳⣤⡿⠀⣯⠿⢿⡷⠀⠙⠦⠾⠁⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⢨⣼⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣾⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⡿⣵⣿⡿⠟⢛⣩⣀⡀⠓⠀⠀⠀⢠⣤⠀⠴⠄⢀⣬⣛⠿⣿⣿⣿⣿⠧⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⣿⣿⡿⣡⣶⣿⣿⣿⣿⣷⣤⣀⠀⢀⣀⣀⣀⣾⣿⣿⣷⣷⡌⢻⣿⣏⢧⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⣿⡿⣰⣏⣹⣋⣻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣻⣿⡙⣟⣹⡜⣿⣏⣯⠆⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⣿⢥⣿⡿⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠟⣿⣿⣹⣿⡎⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⢿⡸⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⢃⠿⠁⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⠃⢿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⡟⠠⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢠⡌⠻⠿⢺⣿⣯⣛⢿⣿⡿⣿⣯⡿⣿⣿⣟⣿⣿⣟⣟⡰⣰⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⢸⡀⠈⠂⠀⠀⠀⠉⠉⠙⠛⠛⠙⠛⠛⠉⠉⠈⠉⠉⠉⠀⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⢸⠂⠀⠀⢀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡀⡼⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⠀⠀⠀⢸⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⢣⢇⣿⡆⠀⠀⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⢸⠅⠀⠀⣸⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⢰⡷⠸⢹⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⠂⠀⠀⣿⢸⡄⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⣸⠃⡁⢸⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀!");
            e.printStackTrace();
        }

    }
    private static void function2() {
        try {
            String query2 = "insert into Job values(4, " +'"'+ "Marketing"+'"'+");";
            System.out.println(query2);
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement statement = conn.createStatement();
            PreparedStatement p = conn.prepareStatement(query2);
            p.execute();
            String query1 = "SELECT * FROM Job";
            ResultSet rs = statement.executeQuery(query1);
            int JobID = rs.getInt("JobID");
            String JobName = rs.getString("JobName");
            System.out.println("Inserted => JobID" + JobID + " Job Name" + JobName);
            
        } catch (SQLException e) {
            System.out.println("⠀⠀⠀⠀⡏⠀⢀⣾⣏⠀⠀⠀⠀⠀⠈⣹⣷⣶⣯⠁⠀⠀⠀⠀⠀⣶⣶⣕⠈⠹⣎⢳⡾⠇⠀⠀⠀\n" + "⠀⠀⠀⠀⠃⠘⢸⣿⣟⢀⣴⣶⣾⣿⣾⣿⣿⣿⣿⣿⣿⣿⣶⣦⡲⣿⣿⣿⡇⠀⢻⣦⣀⠇⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⠀⣼⣿⣼⣷⡹⠟⠛⠻⣿⣿⣿⣿⣿⣿⠟⠉⠻⣿⣷⡽⣿⣿⣿⠀⠀⠉⠛⠃⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⡇⡴⠶⣦⠘⣿⣿⣷⡿⠇⣶⠟⣶⡈⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⢀⢿⣿⣿⣿⣿⡆⠳⣤⡿⠀⣯⠿⢿⡷⠀⠙⠦⠾⠁⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⢨⣼⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣾⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⡿⣵⣿⡿⠟⢛⣩⣀⡀⠓⠀⠀⠀⢠⣤⠀⠴⠄⢀⣬⣛⠿⣿⣿⣿⣿⠧⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⣿⣿⡿⣡⣶⣿⣿⣿⣿⣷⣤⣀⠀⢀⣀⣀⣀⣾⣿⣿⣷⣷⡌⢻⣿⣏⢧⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⣿⡿⣰⣏⣹⣋⣻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣻⣿⡙⣟⣹⡜⣿⣏⣯⠆⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⣿⢥⣿⡿⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠟⣿⣿⣹⣿⡎⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⢿⡸⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⢃⠿⠁⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⠃⢿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⡟⠠⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢠⡌⠻⠿⢺⣿⣯⣛⢿⣿⡿⣿⣯⡿⣿⣿⣟⣿⣿⣟⣟⡰⣰⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⢸⡀⠈⠂⠀⠀⠀⠉⠉⠙⠛⠛⠙⠛⠛⠉⠉⠈⠉⠉⠉⠀⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⢸⠂⠀⠀⢀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡀⡼⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⠀⠀⠀⢸⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⢣⢇⣿⡆⠀⠀⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⢸⠅⠀⠀⣸⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⢰⡷⠸⢹⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⠂⠀⠀⣿⢸⡄⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⣸⠃⡁⢸⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀!");
            e.printStackTrace();
        }

    }
    private static void function3() {
        try {
            String query3 = "UPDATE Job SET JobName = Vet WHERE JobID = 4";
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement statement = conn.createStatement();
            String query1 = "SELECT * FROM Job";
            statement.execute(query3);
            ResultSet rs = statement.executeQuery(query1);
            int JobID = rs.getInt("JobID");
            String JobName = rs.getString("JobName");
            System.out.println("Updated => JobID" + JobID + " Job Name" + JobName);
            
        } catch (SQLException e) {
            System.out.println("⠀⠀⠀⠀⡏⠀⢀⣾⣏⠀⠀⠀⠀⠀⠈⣹⣷⣶⣯⠁⠀⠀⠀⠀⠀⣶⣶⣕⠈⠹⣎⢳⡾⠇⠀⠀⠀\n" + "⠀⠀⠀⠀⠃⠘⢸⣿⣟⢀⣴⣶⣾⣿⣾⣿⣿⣿⣿⣿⣿⣿⣶⣦⡲⣿⣿⣿⡇⠀⢻⣦⣀⠇⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⠀⣼⣿⣼⣷⡹⠟⠛⠻⣿⣿⣿⣿⣿⣿⠟⠉⠻⣿⣷⡽⣿⣿⣿⠀⠀⠉⠛⠃⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⡇⡴⠶⣦⠘⣿⣿⣷⡿⠇⣶⠟⣶⡈⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⢀⢿⣿⣿⣿⣿⡆⠳⣤⡿⠀⣯⠿⢿⡷⠀⠙⠦⠾⠁⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⢨⣼⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣾⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⡿⣵⣿⡿⠟⢛⣩⣀⡀⠓⠀⠀⠀⢠⣤⠀⠴⠄⢀⣬⣛⠿⣿⣿⣿⣿⠧⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⣿⣿⡿⣡⣶⣿⣿⣿⣿⣷⣤⣀⠀⢀⣀⣀⣀⣾⣿⣿⣷⣷⡌⢻⣿⣏⢧⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⣿⡿⣰⣏⣹⣋⣻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣻⣿⡙⣟⣹⡜⣿⣏⣯⠆⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⣿⢥⣿⡿⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠟⣿⣿⣹⣿⡎⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⢿⡸⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⢃⠿⠁⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⠃⢿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⡟⠠⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢠⡌⠻⠿⢺⣿⣯⣛⢿⣿⡿⣿⣯⡿⣿⣿⣟⣿⣿⣟⣟⡰⣰⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⢸⡀⠈⠂⠀⠀⠀⠉⠉⠙⠛⠛⠙⠛⠛⠉⠉⠈⠉⠉⠉⠀⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⢸⠂⠀⠀⢀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡀⡼⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⠀⠀⠀⢸⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⢣⢇⣿⡆⠀⠀⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⢸⠅⠀⠀⣸⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⢰⡷⠸⢹⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⠂⠀⠀⣿⢸⡄⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⣸⠃⡁⢸⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀!");
            e.printStackTrace();
        }

    }
    private static void function4() {
        try {
            String query4 = "DELETE FROM Job WHERE JobID = 4";
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement statement = conn.createStatement();
            String query1 = "SELECT * FROM Job";
            statement.execute(query4);
            ResultSet rs = statement.executeQuery(query1);
            System.out.println("Deleted the Job with ID 4");
            
        } catch (SQLException e) {
            System.out.println("⠀⠀⠀⠀⡏⠀⢀⣾⣏⠀⠀⠀⠀⠀⠈⣹⣷⣶⣯⠁⠀⠀⠀⠀⠀⣶⣶⣕⠈⠹⣎⢳⡾⠇⠀⠀⠀\n" + "⠀⠀⠀⠀⠃⠘⢸⣿⣟⢀⣴⣶⣾⣿⣾⣿⣿⣿⣿⣿⣿⣿⣶⣦⡲⣿⣿⣿⡇⠀⢻⣦⣀⠇⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⠀⣼⣿⣼⣷⡹⠟⠛⠻⣿⣿⣿⣿⣿⣿⠟⠉⠻⣿⣷⡽⣿⣿⣿⠀⠀⠉⠛⠃⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⡇⡴⠶⣦⠘⣿⣿⣷⡿⠇⣶⠟⣶⡈⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⢀⢿⣿⣿⣿⣿⡆⠳⣤⡿⠀⣯⠿⢿⡷⠀⠙⠦⠾⠁⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⢨⣼⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣾⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⡿⣵⣿⡿⠟⢛⣩⣀⡀⠓⠀⠀⠀⢠⣤⠀⠴⠄⢀⣬⣛⠿⣿⣿⣿⣿⠧⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⣿⣿⡿⣡⣶⣿⣿⣿⣿⣷⣤⣀⠀⢀⣀⣀⣀⣾⣿⣿⣷⣷⡌⢻⣿⣏⢧⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⣿⡿⣰⣏⣹⣋⣻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣻⣿⡙⣟⣹⡜⣿⣏⣯⠆⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⣿⢥⣿⡿⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠟⣿⣿⣹⣿⡎⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⢿⡸⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⢃⠿⠁⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⠃⢿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⡟⠠⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢠⡌⠻⠿⢺⣿⣯⣛⢿⣿⡿⣿⣯⡿⣿⣿⣟⣿⣿⣟⣟⡰⣰⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⢸⡀⠈⠂⠀⠀⠀⠉⠉⠙⠛⠛⠙⠛⠛⠉⠉⠈⠉⠉⠉⠀⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⢸⠂⠀⠀⢀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡀⡼⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⠀⠀⠀⢸⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⢣⢇⣿⡆⠀⠀⠀⠀⠀⠀⠀⠀\n" +"⠀⠀⠀⠀⠀⢸⠅⠀⠀⣸⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⢰⡷⠸⢹⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀\n" + "⠀⠀⠀⠀⠀⢸⠂⠀⠀⣿⢸⡄⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⣸⠃⡁⢸⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀!");
            e.printStackTrace();
        }

    }
    ;

    }

//⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡠⣤⣤⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
//⠀⠀⠀⠀⠀⠀⠀⢠⣾⣵⣾⣿⣿⣷⠀⠀⠀⠀⠀⣀⠀⣀⠀⠀⠀⠀⠀⠀⠀⠀
//⠀⠀⠀⠀⠀⠀⠀⠈⢿⣿⡿⠟⠋⣉⣦⣄⢀⢔⡡⠒⠀⢲⣣⠀⠀⠀⠀⠀⠀⠀
//⠀⠀⠀⡠⠔⠒⠒⠂⢄⣧⣤⣶⣿⣿⡿⠛⠈⠺⢄⡀⠈⢻⢿⡄⠀⠀⠀⠀⠀⠀
//⠀⠀⢰⠁⡔⠉⠁⠉⢲⡟⠉⠉⢀⣀⡀⠀⢀⢖⡓⠺⣦⢎⠜⠁⠀⠀⠀⠀⠀⠀
//⠀⠀⠈⢆⠹⣄⠀⠀⣌⠇⢀⡞⢡⠔⠒⠁⠆⢪⠖⣲⣌⠆⠀⠀⠀⠀⠀⠀⠀⠀
//⠀⠀⠀⠀⠑⠌⣁⠖⠋⠀⡼⠀⡕⠉⡽⣆⠀⠸⣀⣫⣼⣼⡶⠀⠀⠀⠀⠀⠀⠀
//⠀⠀⠀⠀⠀⠀⢸⡄⠀⣠⠇⠀⡄⢀⣣⣽⣠⣴⣾⡯⠀⠈⢧⡂⠀⠀⠀⠀⠀⠀
//⠀⠀⠀⠀⠀⠀⢠⠀⠈⠑⠒⠬⢾⠋⠉⠀⠈⠉⠛⠁⠀⠀⠜⠇⠀⠀⠀⠀⡀⠀
//⢀⡀⠀⠀⠀⠀⠈⢤⣀⡠⠯⠶⢼⣀⠀⠀⠀⣀⠤⠀⠒⣹⢸⠀⠀⣀⡴⠋⠀⠀
//⠐⠠⢉⠑⠲⣤⣄⣀⠸⣀⠀⠀⠈⠪⡊⠋⠣⠔⠀⠈⡉⠄⢸⢒⠞⠀⠀⠀⠀⠀
//⡐⣄⠀⠀⠀⠀⠉⠂⡩⢶⣷⣦⣄⡀⠈⠑⠂⢒⠊⠁⢀⣠⡎⠹⠀⠀⠀⠀⢀⠈
//⡑⢌⠳⣄⠀⠀⢠⠊⠀⠘⣆⣤⣿⣿⣷⣦⣤⣼⣶⣾⣿⡿⠁⡇⠀⠀⠀⡔⠁⣠
//⢣⠀⠑⢄⡂⢠⡁⠀⠀⠀⣸⠿⠻⣿⣧⡼⢿⣿⣿⡛⢿⡄⠀⠃⠀⠀⡸⡡⠊⠀
//⠀⢹⡄⠀⠉⠲⡇⠀⠀⡘⢸⣠⣾⠟⢅⠀⠀⠟⢯⣓⣠⡇⠀⠸⣄⠀⢠⠃⠀⠀
// "Great job superstar!!!!"