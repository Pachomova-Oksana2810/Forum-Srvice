package cohort_65.java.forumservice.post.dto.exception;




public class PostNotFoundException extends RuntimeException {
    public PostNotFoundException(String message) {

        super(message);
    }
}
