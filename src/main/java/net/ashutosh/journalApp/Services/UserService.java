package net.ashutosh.journalApp.Services;

import lombok.extern.slf4j.Slf4j;
import net.ashutosh.journalApp.Entity.User;
import net.ashutosh.journalApp.Repository.UserEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Slf4j
@Component
public class UserService {
    @Autowired
    private UserEntryRepository userEntryRepository;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public boolean saveNewEntry(User user){
        try{
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("User"));
            userEntryRepository.save(user);
            return true;
        }
        catch (Exception e){
            log.info("hhahahahahha");
            log.error("error occurred");
            log.warn("warning");
            log.trace("hhahahahahha");
            log.debug("hhahahahahha");

            return false;
        }
    }
    public void saveNewUser(User user){
        userEntryRepository.save(user);
    }

    public List<User> getAll(){
        return userEntryRepository.findAll();
    }
    public void saveUser(User user) {
        userEntryRepository.save(user);
    }
    public void saveAdmin(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("User","ADMIN"));
        userEntryRepository.save(user);
    }

    public Optional <User> findById(ObjectId id){
        return userEntryRepository.findById(id);
    }
    public void deleteById(ObjectId id){
        userEntryRepository.deleteById(id);
    }
    public User findByUserName(String username){
        return userEntryRepository.findByUserName(username);
    }
}
