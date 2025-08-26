import java.util.*;
class Task{
    int id;
    String description;
    String status;
    Task(int id,String description){
        this.id=id;
        this.description=description;
        this.status="Pending";
    }
    Task(int id,String description,String status){
        this.id=id;
        this.description=description;
        this.status=status;
    }
    @Override
    public String toString(){
        return id+" | "+description+" | "+status;
    }
}
public class Main{
    private static ArrayList<Task> tasks=new ArrayList<>();
    private static int TaskCounter=1;
    public static void main(String[] args){
        System.out.println("Welcome to To Do List Console");
        Scanner sc=new Scanner(System.in);
        while(true){
        System.out.println("""
        1.Add a Task
        2.Remove a Task
        3.Update a Task
        4.View all Tasks
        5.Mark task as completed
        6.Exit""");
        System.out.print("Input the number from 1 to 6: ");
        int a=sc.nextInt();
        sc.nextLine();
        switch(a){
            case 1:
                Add_task(sc);
                break;
            case 2:
                Remove_task(sc);
                break;
            case 3:
                Update_task(sc);
                break;
            case 4:
                view_tasks();
                break;
            case 5:
                markCompleted(sc);
                break;
            case 6:
                System.out.println("Existing.");
                return;
            default:
                System.out.println("Enter vaild choice , a number betwwen 1-6.");
        }
    }
    }
    public static void Add_task(Scanner sc){
        System.out.println("Enter the task you need to do: ");
        String description=sc.nextLine();
        tasks.add(new Task(TaskCounter++,description));
        System.out.println("Task added succesfully");
    }
    public static void view_tasks(){
        if(tasks.isEmpty()){
            System.out.println("No tasks are available");
        }
        else{
            System.out.println("\nID | Description | Status");
            System.out.println("-----------------------------");
            for(Task i:tasks){
                System.out.println(i);
            }
        }
    }
    public static void markCompleted(Scanner sc){
        System.out.println("Enter the task you have completed");
        int id=sc.nextInt();
        for(Task i:tasks){
            if(i.id==id){
                i.status="Completed";
                System.out.println(id+" marked as completed");
                return;
            }
        }
    }
    public static void Update_task(Scanner sc){
        System.out.println("Enter the id of description need to change: ");
        int id=sc.nextInt();
        sc.nextLine();
        for(Task i:tasks){
            if(i.id==id){
                System.out.println("Enter the new description: ");
                String newdes=sc.nextLine();
                i.description=newdes;
                System.out.println("The description was updated");
                return;
            }
        }
    }
    public static void Remove_task(Scanner sc){
        System.out.println("Enter the task id that need to be removed");
        int id=sc.nextInt();
        sc.nextLine();
        Iterator<Task> it=tasks.iterator();
        while(it.hasNext()){
            Task i=it.next();
            if(i.id==id){
                it.remove();
                System.out.println("Task removed succesfully");
                return;
            }
        }
    }
}
