import java.sql.*;
import java.util.ArrayList;

public class practice {
    public static void main(String[] args) {
        try {
            String url = "jdbc:mysql://127.0.0.1:3306/mydatabase"; // use your DB name
            String user = "shravya";
            String pass = "shravya@28";

            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(url, user, pass);
            Statement st = connection.createStatement();

            // Select existing data
            String query;
            ResultSet rs;

            ArrayList<String> names = new ArrayList<>();
            names.add("raju");
            names.add("arshad");
            names.add("mauli");
            names.add("devansh");
            names.add("hacker");
            names.add("dhawani");

            // Insert records
            for (int i = 0; i < names.size(); i++) {
                query = "INSERT INTO employees (name, job_title, salary) " +
                        "VALUES ('" + names.get(i) + "', 'software developer', 75000)";
                st.executeUpdate(query);  // ✅ use executeUpdate
            }

            // Now fetch again to see results
            rs = st.executeQuery("SELECT * FROM employees");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " " + rs.getString("name")+ " "+ rs.getInt("salary"));
            }

            rs.close();
            st.close();
            connection.close();
//
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
