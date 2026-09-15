import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthService {

    public boolean register(String username, String password) {

        String sql =
                "INSERT INTO users (username, password) VALUES (?, ?)";

        String hashedPassword =
                PasswordUtil.hashPassword(password);

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, hashedPassword);

            statement.executeUpdate();

            return true;

        } catch (SQLException e) {

            if ("23505".equals(e.getSQLState())) {
                System.out.println("Username already exists!");
            } else {
                e.printStackTrace();
            }

            return false;
        }
    }

    public User login(String username, String password) {

        String sql =
                "SELECT id, username, password " +
                "FROM users " +
                "WHERE username = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, username);

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                String storedPassword =
                        result.getString("password");

                boolean valid =
                        PasswordUtil.verifyPassword(
                                password,
                                storedPassword
                        );

                if (valid) {

                    return new User(
                            result.getInt("id"),
                            result.getString("username"),
                            storedPassword
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}