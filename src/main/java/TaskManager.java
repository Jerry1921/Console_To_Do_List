import java.util.*;

public class TaskManager {
    private Set<Task> tasks;
    private Map<Long, Task> idMap;
    private Map<String, List<Task>> dateMap;

    public TaskManager(){
        tasks = new HashSet<>();
        idMap = new HashMap<>();
        dateMap = new HashMap<>();
    }

    public void addTask(String message, String date){
       Task task = new Task(message, date);
       tasks.add(task);
       idMap.put(task.getId(), task);

       dateMap.computeIfAbsent(date, k -> new ArrayList<>()).add(task);

        System.out.println("\n Task added successfully");
        showAllTasks();
    }

    public void viewById(long id){
        Task task = idMap.get(id);
        if (task != null){
            System.out.println("\n Task Found:");
            System.out.println(task);
        }else {
            System.out.println("\n No task found with ID: "+id);
        }
    }

    public void viewByDate(String date){
        List<Task> taskList = dateMap.get(date);
        if (taskList != null && !taskList.isEmpty()){
            System.out.println("\n Tasks on " + date + ":");
            for (Task task : taskList){
                System.out.println(task);
            }
        }else {
            System.out.println("\n No tasks found for date: "+ date);
        }
    }

    public void deleteTask(long id){
        Task task = idMap.remove(id);
        if (task != null){
            tasks.remove(task);
            List<Task> taskList = dateMap.get(task.getDate());
            if (taskList != null){
                taskList.remove(task);
                if (taskList.isEmpty()) dateMap.remove(task.getDate());
            }
            System.out.println("\n Task deleted successfully!");
        }else {
            System.out.println("\n No task found with ID: "+ id);
        }
        showAllTasks();
    }
    public void showAllTasks(){
        if (tasks.isEmpty()){
            System.out.println("\n No tasks available.");
            return;
        }
        System.out.println("\n Current Tasks: ");
        for (Task task : tasks){
            System.out.println(task);
        }
    }
}
