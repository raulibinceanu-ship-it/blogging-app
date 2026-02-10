package com.example.bloggingapp.controllers;

import com.example.bloggingapp.models.Author;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private List<Author> authors = new ArrayList<>();
    private long currentId = 1;

    // GET /authors
    @GetMapping
    public List<Author> getAll() {
        return authors;
    }

    // GET /authors/1
    @GetMapping("/{id}")
    public Author getById(@PathVariable long id) {
        for (Author author : authors) {
            if (author.getId() == id) {
                return author;
            }
        }
        return null;
    }

    // POST /authors
    @PostMapping
    public Author create(@RequestBody Author body) {
        Author newAuthor = new Author(
                currentId++,
                body.getNome(),
                body.getCognome(),
                body.getEmail(),
                body.getDataDiNascita()
        );
        authors.add(newAuthor);
        return newAuthor;
    }

    // PUT /authors/1
    @PutMapping("/{id}")
    public Author update(@PathVariable long id, @RequestBody Author body) {
        for (Author author : authors) {
            if (author.getId() == id) {
                author.setNome(body.getNome());
                author.setCognome(body.getCognome());
                author.setEmail(body.getEmail());
                author.setDataDiNascita(body.getDataDiNascita());
                return author;
            }
        }
        return null;
    }

    // DELETE /authors/1
    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        authors.removeIf(author -> author.getId() == id);
    }
}
