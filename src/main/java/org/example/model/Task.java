package org.example.model;

import java.time.LocalDate;

public class Task extends AbstractTask {


    private TaskStatus status;
    private Priority priority;
    private LocalDate date;



    public Task(int id, String title, TaskStatus status, Priority priority) {

        super(id, title);
        this.status = status;
        this.priority = priority;
        this.date = LocalDate.now();
    }


    public TaskStatus getStatus() { return status; }



    public void setStatus(TaskStatus status) { this.status = status; }


    public Priority getPriority() { return priority; }


    @Override
    public String getDetails() {
        return id + " | " + title + " | " + status + " | " + priority + " | " + date;
    }

}
