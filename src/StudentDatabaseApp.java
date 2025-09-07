import java.sql.*;

public class StudentDatabaseApp {

    static final String JDBC_URL = "jdbc:mysql://localhost:3306/studentdb";
    static final String USER = "root";
    static final String PASSWORD = "Seth@2002#";

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // create a table
            String createTableSQL = "CREATE TABLE IF NOT EXISTS students ("
                    + "id INT PRIMARY KEY AUTO_INCREMENT, "
                    + "name VARCHAR(100) NOT NULL, "
                    + "age INT NOT NULL, "
                    + "email VARCHAR(100) UNIQUE"
                    + ")";

            try(Connection con = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);

                Statement stmt = con.createStatement()){
                stmt.executeUpdate(createTableSQL);
                System.out.println("Table created successfully!");

                String deleteSQL = "DELETE FROM students";
                stmt.executeUpdate(deleteSQL);


                // Call methods
                insertStudent("Alice", 22, "alice@mail.com");
                insertStudent("Bob", 25, "bob@mail.com");
                insertStudent("Janet", 28, "janet@mail.com");

                updateStudent(1, 23);

                deleteStudent(2);

                displayStudents();

                searchStudentByName("Janet");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    // insert student
    public static void insertStudent(String name, int age, String email) {

        String sql = "INSERT INTO students(name, age, email) VALUES(?, ?, ?)";

        try (Connection con = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            pstmt.setString(3, email);
            pstmt.executeUpdate();
            System.out.println("Inserted: " + name);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // update student
    public static void updateStudent(int id, int newAge) {
        String sql = "UPDATE students SET age = ? WHERE id = ?";
        try (Connection con = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, newAge);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
            System.out.println("Updated student with ID " + id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // delete student
    public static void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection con = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Deleted student with ID " + id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // display all students
    public static void displayStudents() {
        String sql = "SELECT * FROM students";
        try (Connection con = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("ID | Name | Age | Email");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getInt("age") + " | " +
                        rs.getString("email"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Search student by name
    public static void searchStudentByName(String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("Invalid name for search.");
            return;
        }

        String sql = "SELECT * FROM students WHERE name LIKE ?";
        try (Connection con = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, "%" + name + "%");
            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("\nSearch results for name containing: " + name);
                System.out.println("ID | Name | Age | Email");
                System.out.println("--------------------------");
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    System.out.println(rs.getInt("id") + " | " +
                            rs.getString("name") + " | " +
                            rs.getInt("age") + " | " +
                            rs.getString("email"));
                }
                if (!found) {
                    System.out.println("No matching students found.");
                }
            }

        } catch (SQLException e) {
            System.err.println("Error searching student: " + e.getMessage());
        }
    }
}
