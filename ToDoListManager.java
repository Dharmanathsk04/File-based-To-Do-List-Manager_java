
import java.io.*;
import java.util.*;


public class ToDoListManager {
    

    static final String FILE_NAME = "tasks.txt";

    public static void addTask(String task) {

        try(BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME,true))) {

            bw.write(task);
            bw.newLine();

            System.out.println("✅ Task added successfully!");
        } catch(IOException e) {

            System.out.println("Error adding task: "+e.getMessage());
        }

        
    }


    public static void viewTasks() {

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            int count = 1;

            System.out.println("\n---- To-Do List ---");

            while ((line = br.readLine()) != null) {

                System.out.println(count + " " + line);
                count++;
            }

            if (count == 1) {

                System.out.println("No Tasks found!");
            }
        } catch(FileNotFoundException e) {

            System.out.println("No tasks found!");
        } catch (IOException e) {

            System.out.println("Error reading tasks: "+ e.getMessage());
        }
    }


    public static void deleteTask(int taskNo) {

        try{

            File file = new File(FILE_NAME);

            List<String> tasks = new ArrayList<>();

            try(BufferedReader br = new  BufferedReader(new FileReader(file))) {

                String line;

                while ((line = br.readLine()) != null) {

                    tasks.add(line);
                }

            }

            if(taskNo <=0 || taskNo > tasks.size()) {

                System.out.println("❌ Invalid task number!");

                return;
            }

            tasks.remove(taskNo -1);

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {

                for (String t : tasks) {

                    bw.write(t);
                    bw.newLine();
                }
            }

            System.out.println("Task deleted successfully!");
        } catch(IOException e) {

            System.out.println("Error deleting task: " + e.getMessage());
        }
    }



    public static void main(String[] args) {
        

        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n--- To-Do List Manager ---");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4.Exit");
            System.out.println("Enter choice: ");

            choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                case 1:
                System.out.println("Enter task: ");
                String task = sc.nextLine();
                addTask(task);
                break;


                case 2:
                viewTasks();
                break;

                case 3:
                System.out.println("Enter task number to delete: ");
                int taskNo = sc.nextInt();
                deleteTask(taskNo);
                break;

                case 4:

                System.out.println("Exiting To-Do List Manager. Goodbye!");
                break;

                default:
                System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
