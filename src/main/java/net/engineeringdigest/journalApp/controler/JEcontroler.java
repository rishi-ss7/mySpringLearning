package net.engineeringdigest.journalApp.controler;

import net.engineeringdigest.journalApp.Entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")

public class JEcontroler {

    public Map<Long, JournalEntry> journalEntry=new HashMap<>();

    @GetMapping
    public List<JournalEntry> getAll(){
        return new ArrayList<>(journalEntry.values());
    }

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry myEntry){
        journalEntry.put(myEntry.getId(),myEntry);
        return  true;

    }
    @DeleteMapping("id/{myId}")
    public JournalEntry dje(@PathVariable Long myId){
        return journalEntry.remove(myId);
    }
    @PutMapping("id{id}")
    public JournalEntry uje(@PathVariable Long id,@RequestBody JournalEntry myEntry ){
       return journalEntry.put(id, myEntry);
    }


}
