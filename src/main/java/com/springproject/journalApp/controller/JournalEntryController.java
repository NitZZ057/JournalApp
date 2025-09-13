package com.springproject.journalApp.controller;

import com.springproject.journalApp.entity.JournalEntry;
import com.springproject.journalApp.service.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;

    @GetMapping("/get-journals")
    public List<JournalEntry> getAll(){
        return journalEntryService.getAll();
    }

    @GetMapping("/get-journal/{id}")
    public JournalEntry getJournal(@PathVariable ObjectId id){
        return journalEntryService.findById(id).orElse(null);
    }

    @PostMapping("/create-journal")
    public JournalEntry createEntry(@RequestBody JournalEntry journalEntry){
        journalEntry.setDate(LocalDateTime.now());
        journalEntryService.saveEntry(journalEntry);
        return journalEntry;
    }

    @PutMapping("/update-journal/{id}")
    public JournalEntry updateEntry(@PathVariable ObjectId id,@RequestBody JournalEntry newJournalEntry){
        JournalEntry journalEntry = journalEntryService.findById(id).orElse(null);
        if (journalEntry != null) {
            journalEntry.setTitle(newJournalEntry.getTitle() != null && !newJournalEntry.getTitle().equals("")? newJournalEntry.getTitle() : journalEntry.getTitle());
            journalEntry.setContent(newJournalEntry.getContent() != null && !newJournalEntry.getContent().equals("")? newJournalEntry.getContent() : journalEntry.getContent());
        }

        journalEntryService.saveEntry(journalEntry);
        return journalEntry;
    }

    @DeleteMapping("/delete-journal/{id}")
    public boolean deleteEntry(@PathVariable ObjectId id){
        journalEntryService.deleteById(id);
        return true;
    }
}
