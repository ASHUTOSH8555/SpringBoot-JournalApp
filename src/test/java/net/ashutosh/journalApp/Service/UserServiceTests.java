package net.ashutosh.journalApp.Service;

import net.ashutosh.journalApp.Repository.UserEntryRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class UserServiceTests {

    @Autowired
    private UserEntryRepository userEntryRepository;


    @Test
    public void testfindByUserName(){
        assertNotNull(userEntryRepository.findByUserName("Ayush Singh"));
    }

    @ParameterizedTest
    @CsvSource({
            "1,2,3",
            "2,3,5",
            "3,4,7",
            "100,23,123"
    })
    public void test(int a, int b, int expected){
        assertEquals(expected, a+b);
    }
}
