package org.example.service;


import org.example.model.Priority;
import org.example.model.Task;
import org.example.model.TaskStatus;

import java.util.*;

public class TaskService implements Manageable<Task>{



    private List<Task> tasks = new ArrayList<>();
    private Map<Integer, Task> taskMap = new HashMap<>();
    private Set<String> titles = new HashSet<>();
    private int counter = 1;




    @Override
    public void add(Task task) {

        tasks.add(task);
        taskMap.put(task.getId(), task);
        titles.add(task.getTitle());
    }




    public void createTask(String title) {
        Task task = new Task(counter++, title, TaskStatus.NEW, Priority.MEDIUM);
        add(task);
    }





    public void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks.");
            return;
        }
        tasks.forEach(t -> System.out.println(t.getDetails()));
    }





    @Override
    public void remove(int id) {

        tasks.removeIf(t -> t.getId() == id);
        taskMap.remove(id);
    }





    public void changeStatus(int id, TaskStatus status) {


        Task task = taskMap.get(id);
        if (task != null) {
            task.setStatus(status);
        }


    }

    public void sortById() {
        tasks.sort((a, b) -> a.getId() - b.getId());
    }

    public List<Task> getTasks() {
        return tasks;
    }
}
