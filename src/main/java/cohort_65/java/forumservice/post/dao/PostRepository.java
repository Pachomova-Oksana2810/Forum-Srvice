package cohort_65.java.forumservice.post.dao;

import cohort_65.java.forumservice.post.model.Post;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;



public interface PostRepository extends MongoRepository<Post, String> {
    Iterable<Post> findByAuthor(String author);

    @Query("{ tags: { $in: ?0 } }")
    Iterable<Post> findByTagsIn(Iterable<String> tags);

    @Query("{ dateCreated: { $gte: ?0, $lte: ?1 } }")
    Iterable<Post> findByDateCreatedBetween(java.time.LocalDateTime from, java.time.LocalDateTime to);
}
