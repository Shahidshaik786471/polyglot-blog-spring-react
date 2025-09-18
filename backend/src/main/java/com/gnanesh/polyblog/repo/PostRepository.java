package com.gnanesh.polyblog.repo;
import com.gnanesh.polyblog.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PostRepository extends JpaRepository<Post, Long> {}
