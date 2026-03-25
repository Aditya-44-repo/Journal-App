package com.companyname.journalApp.controller;



import com.companyname.journalApp.entity.JournalEntry;
import com.companyname.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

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

    //in journal url if use get i will come to this method
    @GetMapping("/abc") // get gets the op runs the method from the server
public ArrayList<JournalEntry> getAll(){
//        A Collection of values(no key) is returned
//        It is not a List
//        It does not guarantee ordering
//        Takes all values from the Map
//        Copies them into a new ArrayList
        return new ArrayList<>(journalEntries.values()); //Type Conversion
}
    //in journal url if use post i will come to this method

    // the content i write in the body will be taken by this body json file
    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry myEntry){
//        If the key does not exist → entry is added
//        If the key already exists → old value is replaced
    journalEntries.put(myEntry.getId(), myEntry);
    return true;
}
@GetMapping("id/{myId}")
    public JournalEntry getJournalEntryById(@PathVariable Long myId){
//    Looks up the value using the key myId
//    Returns:
//    JournalEntry if key exists
//    null if key does not exist
        return journalEntries.get(myId);
}

    @DeleteMapping ("id/{myId}")
    public JournalEntry deleteJournalEntryById(@PathVariable Long myId){
//        Finds the entry with key myId
//        Removes it from the map
//        Returns the removed value
        return journalEntries.remove(myId);
    }

    @PutMapping("id/{myId}")
    public JournalEntry updateJourneyById(@PathVariable Long id,@RequestBody JournalEntry myEntry){
//        If key exists → replaces old value
//        Returns the previous value
//        If key does not exist → acts like insert
        return journalEntries.put(id, myEntry);
    }
}


