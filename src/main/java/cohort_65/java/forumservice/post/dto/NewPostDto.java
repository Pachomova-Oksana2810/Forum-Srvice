package cohort_65.java.forumservice.post.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

import java.util.Set;

@Getter
public class NewPostDto {
    @NotBlank(message = "Title must not be blank")
    @Size(min = 3, max = 200, message = "Title must be between 3 and 200 characters")
    String title;
    
    @NotBlank(message = "Content must not be blank")
    @Size(min = 10, max = 5000, message = "Content must be between 10 and 5000 characters")
    String content;
    
    @Size(max = 10, message = "Maximum 10 tags allowed")
    Set<String> tags;
}
