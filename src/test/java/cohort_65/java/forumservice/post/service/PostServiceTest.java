package cohort_65.java.forumservice.post.service;

import cohort_65.java.forumservice.post.dao.PostRepository;
import cohort_65.java.forumservice.post.dto.CommentDto;
import cohort_65.java.forumservice.post.dto.NewPostDto;
import cohort_65.java.forumservice.post.dto.PostDto;
import cohort_65.java.forumservice.post.model.Post;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;

@SpringBootTest

class PostServiceTest {
    @Autowired
    PostService postService;

    @Autowired
    ModelMapper modelMapper;

    @MockitoBean
    PostRepository postRepository;

    @Test
    void addNewPost() {
        NewPostDto newPostDto = new NewPostDto("title1", "content1", Set.of("tag1", "tag2"));
        PostDto postDto = PostDto.builder()
                .id("1")
                .title("title1")
                .content("content1")
                .tags(Set.of("tag1", "tag2"))
                .likes(0)
                .dateCreated(LocalDateTime.now())
                .build();

        String author = "author";
        Post post = new Post(newPostDto.getTitle(), newPostDto.getContent(), author, newPostDto.getTags());
        post.setId("1");
        Mockito.when(postRepository.save(any(Post.class))).thenReturn(post);

        PostDto result = postService.addNewPost(newPostDto, author);
        assertThat(result.getId()).isEqualTo("1");
        assertThat(result.getTitle()).isEqualTo("title1");
        assertThat(result.getTitle()).isEqualTo("title1");

        Mockito.verify(postRepository).save(any(Post.class));
    }

    @Test
    void findPostById() {
        String postId = "1";
        Post post = new Post("title1", "content1", "author1", Set.of("tag1"));
        post.setId(postId);
        
        Mockito.when(postRepository.findById(postId)).thenReturn(Optional.of(post));
        
        PostDto result = postService.findPostById(postId);
        
        assertThat(result.getId()).isEqualTo(postId);
        assertThat(result.getTitle()).isEqualTo("title1");
        assertThat(result.getContent()).isEqualTo("content1");
        
        Mockito.verify(postRepository).findById(postId);
    }

    @Test
    void findPostsByAuthor() {
        String author = "author1";
        Post post1 = new Post("title1", "content1", author, Set.of("tag1"));
        post1.setId("1");
        Post post2 = new Post("title2", "content2", author, Set.of("tag2"));
        post2.setId("2");
        
        List<Post> posts = List.of(post1, post2);
        Mockito.when(postRepository.findByAuthor(author)).thenReturn(posts);
        
        List<PostDto> result = postService.findPostsByAuthor(author);
        
        assertThat(result.size()).isEqualTo(2);
        assertThat(result.get(0).getId()).isEqualTo("1");
        assertThat(result.get(1).getId()).isEqualTo("2");
        
        Mockito.verify(postRepository).findByAuthor(author);
    }

    @Test
    void findPostsByTags() {
        List<String> tags = List.of("java", "spring");
        Post post = new Post("title1", "content1", "author1", Set.of("java", "spring"));
        post.setId("1");
        
        List<Post> posts = List.of(post);
        Mockito.when(postRepository.findByTagsIn(tags)).thenReturn(posts);
        
        List<PostDto> result = postService.findPostsByTags(tags);
        
        assertThat(result.size()).isEqualTo(1);
        assertThat(result.get(0).getId()).isEqualTo("1");
        assertThat(result.get(0).getTags()).isEqualTo(Set.of("java", "spring"));
        
        Mockito.verify(postRepository).findByTagsIn(tags);
    }

    @Test
    void findPostsByPeriod() {
        LocalDateTime from = LocalDateTime.of(2024, 1, 1, 0, 0);
        LocalDateTime to = LocalDateTime.of(2024, 12, 31, 23, 59);
        
        Post post = new Post("title1", "content1", "author1", Set.of("tag1"));
        post.setId("1");
        
        List<Post> posts = List.of(post);
        Mockito.when(postRepository.findByDateCreatedBetween(from, to)).thenReturn(posts);
        
        List<PostDto> result = postService.findPostsByPeriod(from, to);
        
        assertThat(result.size()).isEqualTo(1);
        assertThat(result.get(0).getId()).isEqualTo("1");
        
        Mockito.verify(postRepository).findByDateCreatedBetween(from, to);
    }

    @Test
    void addLike() {
        String postId = "1";
        Post post = new Post("title1", "content1", "author1", Set.of("tag1"));
        post.setId(postId);
        
        Post likedPost = new Post("title1", "content1", "author1", Set.of("tag1"));
        likedPost.setId(postId);
        likedPost.addLike();
        
        Mockito.when(postRepository.findById(postId)).thenReturn(Optional.of(post));
        Mockito.when(postRepository.save(any(Post.class))).thenReturn(likedPost);
        
        PostDto result = postService.addLike(postId);
        
        assertThat(result.getId()).isEqualTo(postId);
        assertThat(result.getLikes()).isEqualTo(1);
        
        Mockito.verify(postRepository).findById(postId);
        Mockito.verify(postRepository).save(any(Post.class));
    }

    @Test
    void addComment() {
        String postId = "1";
        CommentDto commentDto = new CommentDto("user1", "Great post!", 0, LocalDateTime.now());
        
        Post post = new Post("title1", "content1", "author1", Set.of("tag1"));
        post.setId(postId);
        
        Post commentedPost = new Post("title1", "content1", "author1", Set.of("tag1"));
        commentedPost.setId(postId);
        
        Mockito.when(postRepository.findById(postId)).thenReturn(Optional.of(post));
        Mockito.when(postRepository.save(any(Post.class))).thenReturn(commentedPost);
        
        PostDto result = postService.addComment(postId, commentDto);
        
        assertThat(result.getId()).isEqualTo(postId);
        
        Mockito.verify(postRepository).findById(postId);
        Mockito.verify(postRepository).save(any(Post.class));
    }

    @Test
    void deletePost() {
        String postId = "1";
        
        Mockito.when(postRepository.existsById(postId)).thenReturn(true);
        Mockito.doNothing().when(postRepository).deleteById(postId);
        
        postService.deletePost(postId);
        
        Mockito.verify(postRepository).existsById(postId);
        Mockito.verify(postRepository).deleteById(postId);
    }

    @Test
    void updatePost() {
        String postId = "1";
        NewPostDto updateDto = new NewPostDto("Updated Title", "Updated Content", Set.of("updated"));
        
        Post existingPost = new Post("title1", "content1", "author1", Set.of("tag1"));
        existingPost.setId(postId);
        
        Post updatedPost = new Post("Updated Title", "Updated Content", "author1", Set.of("updated"));
        updatedPost.setId(postId);
        
        Mockito.when(postRepository.findById(postId)).thenReturn(Optional.of(existingPost));
        Mockito.when(postRepository.save(any(Post.class))).thenReturn(updatedPost);
        
        PostDto result = postService.updatePost(postId, updateDto);
        
        assertThat(result.getId()).isEqualTo(postId);
        assertThat(result.getTitle()).isEqualTo("Updated Title");
        assertThat(result.getContent()).isEqualTo("Updated Content");
        
        Mockito.verify(postRepository).findById(postId);
        Mockito.verify(postRepository).save(any(Post.class));
    }

    // ========== НЕГАТИВНЫЕ ТЕСТЫ ==========

    @Test
    void findPostById_PostNotFound_ThrowsException() {
        String postId = "nonexistent";
        
        Mockito.when(postRepository.findById(postId)).thenReturn(Optional.empty());
        
        assertThrows(RuntimeException.class, () -> {
            postService.findPostById(postId);
        });
        
        Mockito.verify(postRepository).findById(postId);
    }

    @Test
    void findPostsByTags_EmptyTagsList_ReturnsEmptyList() {
        List<String> emptyTags = List.of();
        
        List<PostDto> result = postService.findPostsByTags(emptyTags);
        
        assertThat(result.size()).isEqualTo(0);
        // Репозиторий не должен вызываться для пустого списка тегов
        Mockito.verify(postRepository, Mockito.never()).findByTagsIn(any());
    }

    @Test
    void findPostsByTags_NullTagsList_ReturnsEmptyList() {
        List<PostDto> result = postService.findPostsByTags(null);
        
        assertThat(result.size()).isEqualTo(0);
        // Репозиторий не должен вызываться для null
        Mockito.verify(postRepository, Mockito.never()).findByTagsIn(any());
    }

    @Test
    void addLike_PostNotFound_ThrowsException() {
        String postId = "nonexistent";
        
        Mockito.when(postRepository.findById(postId)).thenReturn(Optional.empty());
        
        assertThrows(RuntimeException.class, () -> {
            postService.addLike(postId);
        });
        
        Mockito.verify(postRepository).findById(postId);
        Mockito.verify(postRepository, Mockito.never()).save(any(Post.class));
    }

    @Test
    void addComment_PostNotFound_ThrowsException() {
        String postId = "nonexistent";
        CommentDto commentDto = new CommentDto("user1", "Comment", 0, LocalDateTime.now());
        
        Mockito.when(postRepository.findById(postId)).thenReturn(Optional.empty());
        
        assertThrows(RuntimeException.class, () -> {
            postService.addComment(postId, commentDto);
        });
        
        Mockito.verify(postRepository).findById(postId);
        Mockito.verify(postRepository, Mockito.never()).save(any(Post.class));
    }

    @Test
    void updatePost_PostNotFound_ThrowsException() {
        String postId = "nonexistent";
        NewPostDto updateDto = new NewPostDto("New Title", "New Content", Set.of("new"));
        
        Mockito.when(postRepository.findById(postId)).thenReturn(Optional.empty());
        
        assertThrows(RuntimeException.class, () -> {
            postService.updatePost(postId, updateDto);
        });
        
        Mockito.verify(postRepository).findById(postId);
        Mockito.verify(postRepository, Mockito.never()).save(any(Post.class));
    }

    @Test
    void updatePost_PartialUpdate_OnlyUpdatesNonNullFields() {
        String postId = "1";
        // DTO с только одним заполненным полем
        NewPostDto partialUpdateDto = new NewPostDto("New Title Only", null, null);
        
        Post existingPost = new Post("Old Title", "Old Content", "author1", Set.of("old"));
        existingPost.setId(postId);
        
        Post updatedPost = new Post("New Title Only", "Old Content", "author1", Set.of("old"));
        updatedPost.setId(postId);
        
        Mockito.when(postRepository.findById(postId)).thenReturn(Optional.of(existingPost));
        Mockito.when(postRepository.save(any(Post.class))).thenReturn(updatedPost);
        
        PostDto result = postService.updatePost(postId, partialUpdateDto);
        
        assertThat(result.getTitle()).isEqualTo("New Title Only");
        // Содержимое и теги должны остаться прежними
        assertThat(result.getContent()).isEqualTo("Old Content");
        
        Mockito.verify(postRepository).findById(postId);
        Mockito.verify(postRepository).save(any(Post.class));
    }

    @Test
    void deletePost_PostDoesNotExist_DoesNothing() {
        String postId = "nonexistent";
        
        Mockito.when(postRepository.existsById(postId)).thenReturn(false);
        
        // Метод должен выполниться без исключений
        postService.deletePost(postId);
        
        Mockito.verify(postRepository).existsById(postId);
        // deleteById не должен вызываться, если пост не существует
        Mockito.verify(postRepository, Mockito.never()).deleteById(postId);
    }

    @Test
    void findPostsByAuthor_NoPostsFound_ReturnsEmptyList() {
        String author = "nonexistent_author";
        
        Mockito.when(postRepository.findByAuthor(author)).thenReturn(List.of());
        
        List<PostDto> result = postService.findPostsByAuthor(author);
        
        assertThat(result.size()).isEqualTo(0);
        Mockito.verify(postRepository).findByAuthor(author);
    }

    @Test
    void findPostsByPeriod_NoPostsInPeriod_ReturnsEmptyList() {
        LocalDateTime from = LocalDateTime.of(2020, 1, 1, 0, 0);
        LocalDateTime to = LocalDateTime.of(2020, 12, 31, 23, 59);
        
        Mockito.when(postRepository.findByDateCreatedBetween(from, to)).thenReturn(List.of());
        
        List<PostDto> result = postService.findPostsByPeriod(from, to);
        
        assertThat(result.size()).isEqualTo(0);
        Mockito.verify(postRepository).findByDateCreatedBetween(from, to);
    }
}