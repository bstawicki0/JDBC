import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBHelper {

    private static final String URL = "jdbc:sqlite:serwis.db";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static List<Object[]> getAllZgloszenia() {
        List<Object[]> list = new ArrayList<>();

        String sql = "SELECT * FROM zgloszenia";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Object[]{
                        rs.getInt("id"),
                        rs.getString("sprzet"),
                        rs.getDouble("koszt_naprawy")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public static void insertZgloszenie(String sprzet, double koszt) {
        String sql = "INSERT INTO zgloszenia (sprzet, koszt_naprawy) VALUES (?, ?)";

        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, sprzet);
            ps.setDouble(2, koszt);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}