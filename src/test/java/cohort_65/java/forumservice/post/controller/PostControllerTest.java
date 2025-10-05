package cohort_65.java.forumservice.post.controller;

import cohort_65.java.forumservice.post.dto.NewPostDto;
import cohort_65.java.forumservice.post.dto.PostDto;
import cohort_65.java.forumservice.post.dto.CommentDto;
import cohort_65.java.forumservice.post.model.Comment;
import cohort_65.java.forumservice.post.model.Post;
import cohort_65.java.forumservice.post.service.PostService;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PostController.class)
class PostControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @MockitoBean
    PostService postService;


    @Test
    void addNewPost() throws Exception {
        NewPostDto newPostDto = new NewPostDto("title1", "content1", Set.of("tag1", "tag2"));
        PostDto postDto = PostDto.builder()
                        .id("1")
                        .title("title1")
                        .content("content1")
                        .tags(Set.of("tag1", "tag2"))
                        .likes(0)
                        .dateCreated(LocalDateTime.now())
                        .build();
        Mockito.when(postService.addNewPost(any(NewPostDto.class), any(String.class))).thenReturn(postDto);

        mockMvc.perform(post("/forum/post/{author}", "author1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newPostDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.title").value("title1"))
                .andExpect(jsonPath("$.content").value("content1"))
                .andExpect(jsonPath("$.likes").value(0));
    }

    @Test
    void findById() throws Exception {
        PostDto postDto = PostDto.builder()
                .id("1")
                .title("Test Title")
                .content("Test Content")
                .tags(Set.of("tag1"))
                .likes(5)
                .dateCreated(LocalDateTime.now())
                .build();
        
        Mockito.when(postService.findPostById("1")).thenReturn(postDto);

        mockMvc.perform(get("/forum/post/{id}", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.title").value("Test Title"))
                .andExpect(jsonPath("$.content").value("Test Content"))
                .andExpect(jsonPath("$.likes").value(5));
    }

    @Test
    void findByAuthor() throws Exception {
        List<PostDto> posts = List.of(
                PostDto.builder()
                        .id("1")
                        .title("Post 1")
                        .content("Content 1")
                        .tags(Set.of("tag1"))
                        .likes(3)
                        .dateCreated(LocalDateTime.now())
                        .build(),
                PostDto.builder()
                        .id("2")
                        .title("Post 2")
                        .content("Content 2")
                        .tags(Set.of("tag2"))
                        .likes(7)
                        .dateCreated(LocalDateTime.now())
                        .build()
        );
        
        Mockito.when(postService.findPostsByAuthor("author1")).thenReturn(posts);

        mockMvc.perform(get("/forum/posts/author/{author}", "author1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value("1"))
                .andExpect(jsonPath("$[0].title").value("Post 1"))
                .andExpect(jsonPath("$[1].id").value("2"))
                .andExpect(jsonPath("$[1].title").value("Post 2"));
    }

    @Test
    void findByTags() throws Exception {
        List<PostDto> posts = List.of(
                PostDto.builder()
                        .id("1")
                        .title("Tagged Post")
                        .content("Content with tags")
                        .tags(Set.of("java", "spring"))
                        .likes(10)
                        .dateCreated(LocalDateTime.now())
                        .build()
        );
        
        Mockito.when(postService.findPostsByTags(List.of("java", "spring"))).thenReturn(posts);

        mockMvc.perform(get("/forum/posts/tags")
                        .param("tags", "java")
                        .param("tags", "spring"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value("1"))
                .andExpect(jsonPath("$[0].title").value("Tagged Post"));
    }

    @Test
    void findByPeriod() throws Exception {
        LocalDateTime from = LocalDateTime.of(2024, 1, 1, 0, 0);
        LocalDateTime to = LocalDateTime.of(2024, 12, 31, 23, 59);
        
        List<PostDto> posts = List.of(
                PostDto.builder()
                        .id("1")
                        .title("Period Post")
                        .content("Post in period")
                        .tags(Set.of("period"))
                        .likes(2)
                        .dateCreated(LocalDateTime.of(2024, 6, 15, 12, 0))
                        .build()
        );
        
        Mockito.when(postService.findPostsByPeriod(any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(posts);

        mockMvc.perform(get("/forum/posts/period")
                        .param("from", "2024-01-01T00:00:00")
                        .param("to", "2024-12-31T23:59:00"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value("1"))
                .andExpect(jsonPath("$[0].title").value("Period Post"));
    }

    @Test
    void addLike() throws Exception {
        PostDto postDto = PostDto.builder()
                .id("1")
                .title("Liked Post")
                .content("Content")
                .tags(Set.of("like"))
                .likes(6)
                .dateCreated(LocalDateTime.now())
                .build();
        
        Mockito.when(postService.addLike("1")).thenReturn(postDto);

        mockMvc.perform(post("/forum/post/{id}/like", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.title").value("Liked Post"))
                .andExpect(jsonPath("$.likes").value(6));
    }

    @Test
    void addComment() throws Exception {
        CommentDto commentDto = new CommentDto("user1", "Great post!", 0, LocalDateTime.now());
        PostDto postDto = PostDto.builder()
                .id("1")
                .title("Commented Post")
                .content("Content")
                .tags(Set.of("comment"))
                .likes(3)
                .dateCreated(LocalDateTime.now())
                .comments(List.of(commentDto))
                .build();
        
        Mockito.when(postService.addComment(anyString(), any(CommentDto.class))).thenReturn(postDto);

        mockMvc.perform(post("/forum/post/{id}/comment", "1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(commentDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.title").value("Commented Post"))
                .andExpect(jsonPath("$.comments").isArray())
                .andExpect(jsonPath("$.comments.length()").value(1));
    }

    @Test
    void deletePost() throws Exception {
        Mockito.doNothing().when(postService).deletePost("1");

        mockMvc.perform(delete("/forum/post/{id}", "1"))
                .andExpect(status().isOk());
        
        Mockito.verify(postService).deletePost("1");
    }

    @Test
    void updatePost() throws Exception {
        NewPostDto updateDto = new NewPostDto("Updated Title", "Updated Content", Set.of("updated"));
        PostDto updatedPost = PostDto.builder()
                .id("1")
                .title("Updated Title")
                .content("Updated Content")
                .tags(Set.of("updated"))
                .likes(5)
                .dateCreated(LocalDateTime.now())
                .build();
        
        Mockito.when(postService.updatePost(anyString(), any(NewPostDto.class))).thenReturn(updatedPost);

        mockMvc.perform(put("/forum/post/{id}", "1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.title").value("Updated Title"))
                .andExpect(jsonPath("$.content").value("Updated Content"));
    }
}