public class Task {

    int id;
    String title;
    String priority;
    String status;

    public Task(int id, String title, String priority, String status) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.status = status;
    }

    public Task(String title, String priority, String status) {
        this.title = title;
        this.priority = priority;
        this.status = status;
    }

    public void display() {

        System.out.println(
                id + " | " +
                title + " | " +
                priority + " | " +
                status
        );
    }
}