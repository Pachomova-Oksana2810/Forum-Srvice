package cohort_65.java.forumservice.post.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class NewCommentDto {
    @NotBlank(message = "Comment message must not be blank")
    @Size(min = 1, max = 1000, message = "Comment must be between 1 and 1000 characters")
    String message;
}
