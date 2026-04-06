package org.example.model;

public abstract class AbstractTask {

    protected int id;
    protected String title;




    public AbstractTask(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public int getId() { return id; }


    public String getTitle() { return title; }



    public abstract String getDetails();
}

