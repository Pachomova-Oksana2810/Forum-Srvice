package cohort_65.java.forumservice.post.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CommentDto {
    @NotBlank(message = "User must not be blank")
    String user;
    
    @NotBlank(message = "Comment message must not be blank")
    @Size(min = 1, max = 1000, message = "Comment must be between 1 and 1000 characters")
    String message;
    
    Integer likes;
    LocalDateTime dateCreated;
}
