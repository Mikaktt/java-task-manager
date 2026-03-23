import java.util.ArrayList;

public class TaskManager {

    private ArrayList<Task> tasks;

    public TaskManager() {
        tasks = new ArrayList<>();
    }

    public void addTask(String title){
        tasks.add(new Task(title));
    }

    public void showTasks(){
        if(tasks.isEmpty()){
            System.out.println("No hay tareas");
            return;
        }
        for(int i = 0; i < tasks.size(); i++){
            System.out.println(i + ". " + tasks.get(i));
        }
    }

    public void completeTask(int index){
        if(index >= 0 && index < tasks.size()){
            tasks.get(index).markAsCompleted();
        }else{
            System.out.println("Índice inválido");
        }
    }


    public void deleteTask(int index){
        if(index >= 0 && index < tasks.size()){
            tasks.remove(index);
        }else{
            System.out.println("Índice inválido");
        }
    }
}
