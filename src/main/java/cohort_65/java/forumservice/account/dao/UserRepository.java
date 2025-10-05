package cohort_65.java.forumservice.account.dao;

import cohort_65.java.forumservice.account.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByLogin(String login);
    boolean existsByLogin(String login);
    void deleteByLogin(String login);
}



