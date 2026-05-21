import java.util.Scanner;

public class Main {

    public static void main(
            String[] args
    ){

        Scanner sc=
                new Scanner(
                        System.in
                );

        TaskManager tm=
                new TaskManager();

        while(true){

            System.out.println(
                    "\n1 Add"+
                    "\n2 View"+
                    "\n3 Update"+
                    "\n4 Delete"+
                    "\n5 Search"+
                    "\n6 Dashboard"+
                    "\n7 Exit"
            );

            int ch=
                    sc.nextInt();

            sc.nextLine();

            switch(ch){

                case 1:

                    System.out.print(
                            "ID:"
                    );

                    int id=
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                            "Title:"
                    );

                    String title=
                            sc.nextLine();

                    System.out.print(
                            "Priority:"
                    );

                    String priority=
                            sc.nextLine();

                    tm.addTask(
                            new Task(
                                    id,
                                    title,
                                    priority,
                                    "Pending"
                            )
                    );

                    break;


                case 2:

                    tm.viewTasks();

                    break;


                case 3:

                    System.out.print(
                            "ID:"
                    );

                    id=
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                            "Status:"
                    );

                    String status=
                            sc.nextLine();

                    tm.updateTask(
                            id,
                            status
                    );

                    break;


                case 4:

                    System.out.print(
                            "ID:"
                    );

                    id=
                            sc.nextInt();

                    tm.deleteTask(
                            id
                    );

                    break;


                case 5:

                    System.out.print(
                            "Title:"
                    );

                    String t=
                            sc.nextLine();

                    tm.searchTask(
                            t
                    );

                    break;


                case 6:

                    tm.dashboard();

                    break;


                case 7:

                    System.exit(
                            0
                    );

            }

        }

    }

}