package com.example.listadetareas;


public class Task {
    private String title;
    private boolean isDone;
    private boolean isEditing;

    public Task(){ }

    public Task(String title){

        this.title = title;
        this.isDone=false;
        this.isEditing=false;
    }
    public String getTitle() {
        return title;
    }

    public boolean isDone() {
        return isDone;
    }

    public void setDone(boolean done) {
        isDone = done;
    }
    public boolean isEditing(){

        return isEditing;
    }
}
