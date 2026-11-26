package net.ashutosh.journalApp.Services;

import lombok.extern.slf4j.Slf4j;
import net.ashutosh.journalApp.Entity.JournalEntry;
import net.ashutosh.journalApp.Repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import net.ashutosh.journalApp.Entity.User;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
@Slf4j
@Component
public class JournalEntryService {
    @Autowired
    private JournalEntryRepository journalEntryRepository;
    @Autowired
    private UserService userService;

    @Transactional
    public void saveEntry(JournalEntry journalEntry, String userName){
        try{
            User user = userService.findByUserName(userName);
            journalEntry.setDate(LocalDateTime.now());
            JournalEntry saved = journalEntryRepository.save(journalEntry);
            user.getJournalEntries().add(saved);
//          user.setUserName(null); // Agar Transactional Annotation nhi lga hoga toh ye exception throw krarega
             // kyuki User Entity me username aur password not null annotaion lga hua hai aur ye username
             // ko null kr rha hai jise conflict ho rha hai.
            userService.saveNewEntry(user);
        }
        catch (Exception e) {
            log.error("Exception occurred while saving journal entry", e);
            throw e;
        }
    }
    public void saveEntry(JournalEntry journalEntry)
    {
        journalEntryRepository.save(journalEntry);
    }

    public List<JournalEntry> getAll(){
        return journalEntryRepository.findAll();
    }

    public Optional <JournalEntry> findById(ObjectId id){
        return journalEntryRepository.findById(id);
    }
    public void deleteById(ObjectId id, String userName){
        User user = userService.findByUserName(userName);
        user.getJournalEntries().removeIf(x -> x.getId().equals(id));
        userService.saveNewEntry(user );
        journalEntryRepository.deleteById(id);
    }
}
