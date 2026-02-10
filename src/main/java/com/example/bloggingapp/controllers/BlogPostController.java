package com.example.bloggingapp.controllers;

import com.example.bloggingapp.models.BlogPost;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/blogPosts")
public class BlogPostController {

    private List<BlogPost> blogPosts = new ArrayList<>();
    private long currentId = 1;

    // GET /blogPosts
    @GetMapping
    public List<BlogPost> getAll() {
        return blogPosts;
    }

    // GET /blogPosts/1
    @GetMapping("/{id}")
    public BlogPost getById(@PathVariable long id) {
        for (BlogPost post : blogPosts) {
            if (post.getId() == id) {
                return post;
            }
        }
        return null;
    }

    // POST /blogPosts
    @PostMapping
    public BlogPost create(@RequestBody BlogPost body) {
        BlogPost newPost = new BlogPost(
                currentId++,
                body.getCategoria(),
                body.getTitolo(),
                body.getContenuto(),
                body.getTempoDiLettura()
        );
        blogPosts.add(newPost);
        return newPost;
    }

    // PUT /blogPosts/1
    @PutMapping("/{id}")
    public BlogPost update(@PathVariable long id, @RequestBody BlogPost body) {
        for (BlogPost post : blogPosts) {
            if (post.getId() == id) {
                post.setCategoria(body.getCategoria());
                post.setTitolo(body.getTitolo());
                post.setContenuto(body.getContenuto());
                post.setTempoDiLettura(body.getTempoDiLettura());
                return post;
            }
        }
        return null;
    }

    // DELETE /blogPosts/1
    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        blogPosts.removeIf(post -> post.getId() == id);
    }
}
