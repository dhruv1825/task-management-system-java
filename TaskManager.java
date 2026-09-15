import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TaskManager {

    private int userId;

    public TaskManager(int userId) {
        this.userId = userId;
    }

    public void addTask(Task task) {

        String sql =
                "INSERT INTO tasks (user_id, title, priority, status) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, userId);
            statement.setString(2, task.title);
            statement.setString(3, task.priority);
            statement.setString(4, task.status);

            statement.executeUpdate();

            System.out.println("Task Added Successfully!");

        } catch (SQLException e) {

            if ("23505".equals(e.getSQLState())) {

                System.out.println(
                        "A task with this title already exists!"
                );

            } else {

                System.out.println(
                        "Failed to add task!"
                );

                e.printStackTrace();
            }
        }
    }

    public void viewTasks() {

        String sql =
                "SELECT id, title, priority, status " +
                "FROM tasks " +
                "WHERE user_id = ? " +
                "ORDER BY id";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            ResultSet result = statement.executeQuery();

            boolean found = false;

            System.out.println("\n===== MY TASKS =====");

            System.out.println(
                    "ID | TITLE | PRIORITY | STATUS"
            );

            System.out.println(
                    "------------------------------------------------"
            );

            while (result.next()) {

                found = true;

                Task task = new Task(
                        result.getInt("id"),
                        result.getString("title"),
                        result.getString("priority"),
                        result.getString("status")
                );

                task.display();
            }

            if (!found) {
                System.out.println("No Tasks Available");
            }

        } catch (SQLException e) {

            System.out.println(
                    "Failed to load tasks!"
            );

            e.printStackTrace();
        }
    }

    public void updateTask(
            int id,
            String title,
            String priority,
            String status) {

        String sql =
                "UPDATE tasks " +
                "SET title = ?, priority = ?, status = ? " +
                "WHERE id = ? AND user_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, title);
            statement.setString(2, priority);
            statement.setString(3, status);
            statement.setInt(4, id);
            statement.setInt(5, userId);

            int rows = statement.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Task Updated Successfully!"
                );

            } else {

                System.out.println(
                        "Task Not Found!"
                );
            }

        } catch (SQLException e) {

            if ("23505".equals(e.getSQLState())) {

                System.out.println(
                        "A task with this title already exists!"
                );

            } else {

                System.out.println(
                        "Failed to update task!"
                );

                e.printStackTrace();
            }
        }
    }

    public void deleteTask(int id) {

        String sql =
                "DELETE FROM tasks " +
                "WHERE id = ? AND user_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            statement.setInt(2, userId);

            int rows = statement.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Task Deleted Successfully!"
                );

            } else {

                System.out.println(
                        "Task Not Found!"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Failed to delete task!"
            );

            e.printStackTrace();
        }
    }

    public void searchTask(String title) {

        String sql =
                "SELECT id, title, priority, status " +
                "FROM tasks " +
                "WHERE user_id = ? " +
                "AND title ILIKE ? " +
                "ORDER BY id";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, userId);
            statement.setString(2, "%" + title + "%");

            ResultSet result = statement.executeQuery();

            boolean found = false;

            System.out.println("\n===== SEARCH RESULTS =====");

            System.out.println(
                    "ID | TITLE | PRIORITY | STATUS"
            );

            System.out.println(
                    "------------------------------------------------"
            );

            while (result.next()) {

                found = true;

                Task task = new Task(
                        result.getInt("id"),
                        result.getString("title"),
                        result.getString("priority"),
                        result.getString("status")
                );

                task.display();
            }

            if (!found) {

                System.out.println(
                        "No Match Found"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Search failed!"
            );

            e.printStackTrace();
        }
    }

    public void dashboard() {

        String sql =
                "SELECT " +
                "COUNT(*) AS total, " +
                "COUNT(*) FILTER " +
                "(WHERE status = 'Completed') AS completed, " +
                "COUNT(*) FILTER " +
                "(WHERE status = 'Pending') AS pending, " +
                "COUNT(*) FILTER " +
                "(WHERE status = 'In Progress') AS in_progress " +
                "FROM tasks " +
                "WHERE user_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                int total =
                        result.getInt("total");

                int completed =
                        result.getInt("completed");

                int pending =
                        result.getInt("pending");

                int inProgress =
                        result.getInt("in_progress");

                System.out.println(
                        "\n================================"
                );

                System.out.println(
                        "          DASHBOARD"
                );

                System.out.println(
                        "================================"
                );

                System.out.println(
                        "Total Tasks      : " + total
                );

                System.out.println(
                        "Completed Tasks  : " + completed
                );

                System.out.println(
                        "Pending Tasks    : " + pending
                );

                System.out.println(
                        "In Progress      : " + inProgress
                );

                System.out.println(
                        "================================"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Failed to load dashboard!"
            );

            e.printStackTrace();
        }
    }
}