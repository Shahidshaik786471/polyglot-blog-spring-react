package com.gnanesh.polyblog.controller;
import com.gnanesh.polyblog.entity.Post;
import com.gnanesh.polyblog.repo.PostRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/posts")
@CrossOrigin(origins="*")
public class PostController {
  private final PostRepository repo;
  public PostController(PostRepository repo){this.repo = repo;}
  @GetMapping public List<Post> all(){ return repo.findAll(); }
  @PostMapping public Post create(@RequestBody Post p){ return repo.save(p); }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ repo.deleteById(id); }
}
