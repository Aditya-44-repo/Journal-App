package com.companyname.journalApp.controller;



import com.companyname.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

// controller is a special component or class that handales the https requests
//methods in controller should be public so that they can be accessed and invoked by the spring framework or external http request
//end points(Https links) will be exposed from the server for access, it will be returned to json file
@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private Map<Long, JournalEntry> journalEntries= new HashMap();
    @GetMapping
public ArrayList<JournalEntry> getAll(){
     return new ArrayList<>(journalEntries.values());
}

@PostMapping
    public  void createEntry(){

}
}


