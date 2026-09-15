import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AuthService authService = new AuthService();

        while (true) {

            System.out.println("\n================================");
            System.out.println("      TASK MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.println("\n===== REGISTER =====");

                    System.out.print("Enter username: ");
                    String username = sc.nextLine().trim();

                    System.out.print("Enter password: ");
                    String password = sc.nextLine();

                    if (username.isEmpty() || password.isEmpty()) {
                        System.out.println(
                                "Username and password cannot be empty!"
                        );
                        break;
                    }

                    if (username.length() < 3) {
                        System.out.println(
                                "Username must contain at least 3 characters!"
                        );
                        break;
                    }

                    if (password.length() < 4) {
                        System.out.println(
                                "Password must contain at least 4 characters!"
                        );
                        break;
                    }

                    boolean registered =
                            authService.register(username, password);

                    if (registered) {
                        System.out.println(
                                "Registration Successful!"
                        );
                    } else {
                        System.out.println(
                                "Registration Failed!"
                        );
                    }

                    break;

                case 2:

                    System.out.println("\n===== LOGIN =====");

                    System.out.print("Enter username: ");
                    username = sc.nextLine().trim();

                    System.out.print("Enter password: ");
                    password = sc.nextLine();

                    User user =
                            authService.login(username, password);

                    if (user != null) {

                        System.out.println(
                                "\nLogin Successful!"
                        );

                        System.out.println(
                                "Welcome, " + user.getUsername() + "!"
                        );

                        taskMenu(sc, user);

                    } else {

                        System.out.println(
                                "Invalid username or password!"
                        );
                    }

                    break;

                case 3:

                    System.out.println(
                            "\nThank you for using Task Management System!"
                    );

                    sc.close();
                    return;

                default:

                    System.out.println(
                            "Invalid choice! Please try again."
                    );
            }
        }
    }

    public static void taskMenu(Scanner sc, User user) {

        TaskManager tm =
                new TaskManager(user.getId());

        while (true) {

            System.out.println("\n================================");
            System.out.println("          TASK MENU");
            System.out.println("================================");

            System.out.println(
                    "Logged in as: " + user.getUsername()
            );

            System.out.println("--------------------------------");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Search Task");
            System.out.println("6. Dashboard");
            System.out.println("7. Logout");
            System.out.println("--------------------------------");

            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(
                        "Please enter a valid number!"
                );
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.println("\n===== ADD TASK =====");

                    System.out.print("Enter task title: ");
                    String title = sc.nextLine().trim();

                    if (title.isEmpty()) {
                        System.out.println(
                                "Task title cannot be empty!"
                        );
                        break;
                    }

                    if (title.length() > 150) {
                        System.out.println(
                                "Task title cannot exceed 150 characters!"
                        );
                        break;
                    }

                    String priority =
                            getPriority(sc);

                    if (priority == null) {
                        break;
                    }

                    Task newTask =
                            new Task(
                                    title,
                                    priority,
                                    "Pending"
                            );

                    tm.addTask(newTask);

                    break;

                case 2:

                    System.out.println("\n===== MY TASKS =====");

                    tm.viewTasks();

                    break;

                case 3:

                    System.out.println("\n===== UPDATE TASK =====");

                    int updateId =
                            getTaskId(sc);

                    if (updateId == -1) {
                        break;
                    }

                    System.out.print("Enter new title: ");

                    String updateTitle =
                            sc.nextLine().trim();

                    if (updateTitle.isEmpty()) {
                        System.out.println(
                                "Task title cannot be empty!"
                        );
                        break;
                    }

                    if (updateTitle.length() > 150) {
                        System.out.println(
                                "Task title cannot exceed 150 characters!"
                        );
                        break;
                    }

                    String updatePriority =
                            getPriority(sc);

                    if (updatePriority == null) {
                        break;
                    }

                    String updateStatus =
                            getStatus(sc);

                    if (updateStatus == null) {
                        break;
                    }

                    tm.updateTask(
                            updateId,
                            updateTitle,
                            updatePriority,
                            updateStatus
                    );

                    break;

                case 4:

                    System.out.println("\n===== DELETE TASK =====");

                    int deleteId =
                            getTaskId(sc);

                    if (deleteId == -1) {
                        break;
                    }

                    tm.deleteTask(deleteId);

                    break;

                case 5:

                    System.out.println("\n===== SEARCH TASK =====");

                    System.out.print(
                            "Enter title to search: "
                    );

                    String searchTitle =
                            sc.nextLine().trim();

                    if (searchTitle.isEmpty()) {
                        System.out.println(
                                "Search text cannot be empty!"
                        );
                        break;
                    }

                    tm.searchTask(searchTitle);

                    break;

                case 6:

                    tm.dashboard();

                    break;

                case 7:

                    System.out.println(
                            "\nLogged out successfully!"
                    );

                    return;

                default:

                    System.out.println(
                            "Invalid choice! Please try again."
                    );
            }
        }
    }

    private static String getPriority(Scanner sc) {

        while (true) {

            System.out.println("\nSelect Priority:");
            System.out.println("1. Low");
            System.out.println("2. Medium");
            System.out.println("3. High");
            System.out.println("4. Cancel");

            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    return "Low";

                case "2":
                    return "Medium";

                case "3":
                    return "High";

                case "4":
                    return null;

                default:
                    System.out.println(
                            "Invalid choice! Please select 1-4."
                    );
            }
        }
    }

    private static String getStatus(Scanner sc) {

        while (true) {

            System.out.println("\nSelect Status:");
            System.out.println("1. Pending");
            System.out.println("2. In Progress");
            System.out.println("3. Completed");
            System.out.println("4. Cancel");

            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    return "Pending";

                case "2":
                    return "In Progress";

                case "3":
                    return "Completed";

                case "4":
                    return null;

                default:
                    System.out.println(
                            "Invalid choice! Please select 1-4."
                    );
            }
        }
    }

    private static int getTaskId(Scanner sc) {

        System.out.print("Enter Task ID: ");

        try {

            int id =
                    Integer.parseInt(sc.nextLine());

            if (id <= 0) {
                System.out.println(
                        "Task ID must be greater than 0!"
                );
                return -1;
            }

            return id;

        } catch (NumberFormatException e) {

            System.out.println(
                    "Please enter a valid Task ID!"
            );

            return -1;
        }
    }
}