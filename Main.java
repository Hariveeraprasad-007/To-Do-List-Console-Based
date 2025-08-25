import java.util.*;
public class Main{
    public static void main(String[] args){
        System.out.println("Welcome to To Do List Console");
        System.out.println("""
        1.Add a Task
        2.Remove a Task
        3.Update a Task
        4.View all Tasks
        5.Mark task as completed
        6.Exit""");
        System.out.print("Input the number from 1 to 6: ");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        switch(a){
            case 1:
                Add_task(sc);
                break;
            case 2:
                Remove_task(sc);
                break;
            case 3:
                Update_task(sc);
            case 4:
                view_tasks();
                break;
            case 5:
                markCompleted(sc);
                break;
            case 6:
                System.out.println("Existing.");
                break;
            default:
                System.out.println("Enter vaild choice , a number betwwen 1-6.");
        }
    }
}