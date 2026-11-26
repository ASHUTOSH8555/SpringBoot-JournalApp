package net.ashutosh.journalApp.Controller;

import net.ashutosh.journalApp.Entity.User;
import net.ashutosh.journalApp.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserService userService;

    @GetMapping("/health-check")  // health-check end point hai, jo ki URL ka path hai mtlb agr hum localhost:8080/health-check search karenge toh hme "OK" dikhega.
    public String healthcheck(){
        return "ok";
    }

    @PostMapping("/create-user")
    public void createUser(@RequestBody User user) {
        userService.saveNewEntry(user);
    }
}
