package cohort_65.java.forumservice.post.controller;

import cohort_65.java.forumservice.post.dto.NewPostDto;
import cohort_65.java.forumservice.post.dto.PostDto;
import cohort_65.java.forumservice.post.dto.CommentDto;
import cohort_65.java.forumservice.post.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/forum")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping("/post/{author}")
    public PostDto addNewPost(@RequestBody NewPostDto newPostDto,
                              @PathVariable String author) {
        return postService.addNewPost(newPostDto, author);
    }

    @GetMapping("/post/{id}")
    public PostDto findById(@PathVariable String id) {
        return postService.findPostById(id);
    }

    @GetMapping("/posts/author/{author}")
    public List<PostDto> findByAuthor(@PathVariable String author) {
        return postService.findPostsByAuthor(author);
    }

    @GetMapping("/posts/tags")
    public List<PostDto> findByTags(@RequestParam List<String> tags) {
        return postService.findPostsByTags(tags);
    }

    @GetMapping("/posts/period")
    public List<PostDto> findByPeriod(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        return postService.findPostsByPeriod(from, to);
    }

    @PostMapping("/post/{id}/like")
    public PostDto addLike(@PathVariable String id) {
        return postService.addLike(id);
    }

    @PostMapping("/post/{id}/comment")
    public PostDto addComment(@PathVariable String id, @RequestBody CommentDto commentDto) {
        return postService.addComment(id, commentDto);
    }

    @DeleteMapping("/post/{id}")
    public void deletePost(@PathVariable String id) {
        postService.deletePost(id);
    }

    @PutMapping("/post/{id}")
    public PostDto updatePost(@PathVariable String id, @RequestBody NewPostDto updateDto) {
        return postService.updatePost(id, updateDto);
    }


}
