package com.companyname.journalApp.entity;

public class JournalEntry {

    private long id;
    private String title;
    private  String context;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContext() {
        return context;
    }

    public void setContext(String context) {
        this.context = context;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
//object of this class will have key value pair of the variables(key) value given when created instance
// also all the methods this class posses is also called from this class
// class is also a datatype whose variable which will have objects(key and vaulue) all the variables present in this class