package com.kunal.playground;

import java.util.List;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

@Controller
public class BookController {
    private final Library library;

    public BookController(Library library) {
        this.library = library;
    }

    @QueryMapping
    public List<Book> books() {
        return library.books();
    }

    @QueryMapping
    public Book book(@Argument String id) {
        return library.book(id).orElse(null);
    }

    @QueryMapping
    public Author author(@Argument String id) {
        return library.author(id).orElse(null);
    }

    @SchemaMapping
    public Author author(Book book) {
        return library.author(book.authorId()).orElseThrow();
    }

    @SchemaMapping
    public List<Book> books(Author author) {
        return library.booksBy(author.id());
    }
}
