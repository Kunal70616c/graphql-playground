package com.kunal.playground;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.graphql.test.autoconfigure.GraphQlTest;
import org.springframework.context.annotation.Import;
import org.springframework.graphql.test.tester.GraphQlTester;

@GraphQlTest(BookController.class)
@Import(Library.class)
class BookControllerTest {
    @Autowired
    GraphQlTester tester;

    @Test
    void returnsBookWithAuthor() {
        tester.document("{ book(id: \"1\") { title author { name } } }")
                .execute()
                .path("book.title").entity(String.class).isEqualTo("Dune")
                .path("book.author.name").entity(String.class).isEqualTo("Frank Herbert");
    }
}
