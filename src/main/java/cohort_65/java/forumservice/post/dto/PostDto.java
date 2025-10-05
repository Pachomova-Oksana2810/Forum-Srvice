package cohort_65.java.forumservice.post.dto;

import cohort_65.java.forumservice.post.model.Comment;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostDto {
    @Setter
    String id;
    String title;
    String content;
    @Singular
    Set<String> tags;
    int likes;
    LocalDateTime dateCreated;
    @Singular
    List<CommentDto> comments;
}
