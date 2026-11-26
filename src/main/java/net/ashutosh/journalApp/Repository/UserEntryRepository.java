package net.ashutosh.journalApp.Repository;

import net.ashutosh.journalApp.Entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserEntryRepository extends MongoRepository<User, ObjectId> {
    User findByUserName(String username);

    void deleteByuserName(String username);
}
