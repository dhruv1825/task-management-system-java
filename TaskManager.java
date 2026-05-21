import java.util.ArrayList;

public class TaskManager {

    ArrayList<Task> tasks=
            new ArrayList<>();


    public void addTask(
            Task task
    ){

        tasks.add(task);

        System.out.println(
                "Task Added"
        );
    }


    public void viewTasks(){

        if(tasks.isEmpty()){

            System.out.println(
                    "No Tasks Available"
            );

            return;
        }

        for(
                Task t
                :
                tasks
        ){

            t.display();
        }
    }


    public void updateTask(
            int id,
            String status
    ){

        for(
                Task t
                :
                tasks
        ){

            if(
                    t.id
                    ==
                    id
            ){

                t.status=
                        status;

                System.out.println(
                        "Updated"
                );

                return;
            }
        }

        System.out.println(
                "Task Not Found"
        );
    }



    public void deleteTask(
            int id
    ){

        for(
                int i=0;
                i<tasks.size();
                i++
        ){

            if(
                    tasks.get(i).id
                    ==
                    id
            ){

                tasks.remove(i);

                System.out.println(
                        "Deleted"
                );

                return;
            }
        }

        System.out.println(
                "Task Not Found"
        );
    }



    public void searchTask(
            String title
    ){

        for(
                Task t
                :
                tasks
        ){

            if(
                    t.title
                    .equalsIgnoreCase(
                            title
                    )
            ){

                t.display();

                return;
            }
        }

        System.out.println(
                "No Match"
        );
    }



    public void dashboard(){

        int completed=0;

        int pending=0;

        for(
                Task t
                :
                tasks
        ){

            if(
                    t.status
                    .equalsIgnoreCase(
                            "Completed"
                    )
            ){

                completed++;

            }

            else{

                pending++;

            }
        }


        System.out.println(
                "\nTotal:"
                +
                tasks.size()
        );

        System.out.println(
                "Completed:"
                +
                completed
        );

        System.out.println(
                "Pending:"
                +
                pending
        );
    }

}