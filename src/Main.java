import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        int option;


        do{
            System.out.println("\n--- TO DO LIST ---");
            System.out.println("1. Añadir Tarea");
            System.out.println("2. Ver Tareas");
            System.out.println("3. Completar una tarea");
            System.out.println("4. Eliminar tarea");
            System.out.println("0. Salir");
            System.out.print("Elige opción: ");

            option = sc.nextInt();
            sc.nextLine(); // Limpiamos buffer

            switch(option){
                case 1:
                    System.out.print("Título: ");
                    String title = sc.nextLine();
                    manager.addTask(title);
                    break;
                case 2:
                    manager.showTasks();
                    break;
                case 3:
                    System.out.print("Índice: ");
                    int indexC = sc.nextInt();
                    manager.completeTask(indexC);
                    break;
                case 4:
                    System.out.print("Índice: ");
                    int indexD = sc.nextInt();
                    manager.deleteTask(indexD);
                    break;
                case 0:
                    System.out.println("ADIÓS!");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }while(option != 0);
    sc.close();
    }
}