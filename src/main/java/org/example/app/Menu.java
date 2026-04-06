package org.example.app;



import org.example.exception.InvalidInputException;
import org.example.model.TaskStatus;
import org.example.service.TaskService;
import org.example.util.FileManager;

import java.util.Scanner;

public class Menu {


    private TaskService service = new TaskService();

    private FileManager fileManager = new FileManager();

    private Scanner scanner = new Scanner(System.in);





    public void start() {

        while (true) {


            try {

                System.out.println("1. Add Task");
                System.out.println("2. Show Tasks");
                System.out.println("3. Delete Task");
                System.out.println("4. Change Status");
                System.out.println("5. Sort Tasks");
                System.out.println("6. Save to File");
                System.out.println("0. Exit");

                int choice = Integer.parseInt(scanner.nextLine());


                switch (choice) {

                    case 1:
                        System.out.print("Enter title: ");
                        service.createTask(scanner.nextLine());
                        break;


                    case 2:
                        service.showTasks();
                        break;


                    case 3:
                        System.out.print("Enter ID: ");
                        service.remove(Integer.parseInt(scanner.nextLine()));
                        break;


                    case 4:
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        service.changeStatus(id, TaskStatus.DONE);
                        break;


                    case 5:
                        service.sortById();
                        break;



                    case 6:
                        fileManager.save(service.getTasks());
                        break;



                    case 0:
                        return;

                    default:
                        throw new InvalidInputException("Wrong choice!");
                }



            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }




        }



    }
}
