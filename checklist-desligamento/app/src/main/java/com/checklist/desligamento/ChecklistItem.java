package com.checklist.desligamento;

public class ChecklistItem {
    private int id;
    private String title;
    private String description;
    private String system; // eSocial, FGTS Digital, Empregador Web
    private boolean completed;
    private int order;
    
    public ChecklistItem(int id, String title, String description, String system, int order) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.system = system;
        this.order = order;
        this.completed = false;
    }
    
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getSystem() { return system; }
    public boolean isCompleted() { return completed; }
    public int getOrder() { return order; }
    
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
