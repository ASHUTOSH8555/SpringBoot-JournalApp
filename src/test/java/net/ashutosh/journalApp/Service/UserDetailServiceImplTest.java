package net.ashutosh.journalApp.Service;

import net.ashutosh.journalApp.Entity.User;
import net.ashutosh.journalApp.Repository.UserEntryRepository;
import net.ashutosh.journalApp.Services.UserDetailServiceImpl;
import net.ashutosh.journalApp.Services.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;

import static org.mockito.Mockito.*;

public class UserDetailServiceImplTest {

    @InjectMocks
    private UserDetailServiceImpl userDetailService;

    @Mock
    private UserEntryRepository userEntryRepository;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.initMocks(this);
    }


    @Test
    void loadUserByUsernameTest(){
        when(userEntryRepository.findByUserName(ArgumentMatchers.anyString())).thenReturn(User.builder().userName("Ayush Singh").password("sdfsdnsd").roles(new ArrayList<>()).build());
        UserDetails user = userDetailService.loadUserByUsername("Ayush Singh");
        Assertions.assertNotNull(user);
    }
}
