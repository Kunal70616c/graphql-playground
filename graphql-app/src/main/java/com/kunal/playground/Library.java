package com.kunal.playground;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

/** In-memory sample data. */
@Repository
public class Library {
    private final List<Author> authors = List.of(
                new Author("1", "Frank Herbert"),
                new Author("2", "Jane Austen"),
                new Author("3", "Charles Dickens"),
                new Author("4", "George Orwell"),
                new Author("5", "J.R.R. Tolkien"),
                new Author("6", "Agatha Christie"),
                new Author("7", "Arthur Conan Doyle"),
                new Author("8", "Fyodor Dostoevsky"),
                new Author("9", "Leo Tolstoy"),
                new Author("10", "Mark Twain"),
                new Author("11", "Jules Verne"),
                new Author("12", "H.G. Wells"),
                new Author("13", "Mary Shelley"),
                new Author("14", "Charlotte Bronte"),
                new Author("15", "Emily Bronte"),
                new Author("16", "Virginia Woolf"),
                new Author("17", "Ernest Hemingway"),
                new Author("18", "F. Scott Fitzgerald"),
                new Author("19", "John Steinbeck"),
                new Author("20", "R.K. Narayan"),
                new Author("21", "Rabindranath Tagore"),
                new Author("22", "Salman Rushdie"),
                new Author("23", "Isaac Asimov"),
                new Author("24", "Arthur C. Clarke"),
                new Author("25", "Ursula K. Le Guin"),
                new Author("26", "Gabriel Garcia Marquez"),
                new Author("27", "Harper Lee"),
                new Author("28", "Aldous Huxley"),
                new Author("29", "Ray Bradbury"),
                new Author("30", "Oscar Wilde"),
                new Author("31", "Bram Stoker"),
                new Author("32", "Herman Melville"),
                new Author("33", "Franz Kafka"));

    private final List<Book> books = List.of(
                new Book("1", "Dune", "1"),
                new Book("2", "Emma", "2"),
                new Book("3", "Persuasion", "2"),
                new Book("4", "Pride and Prejudice", "2"),
                new Book("5", "Sense and Sensibility", "2"),
                new Book("6", "Mansfield Park", "2"),
                new Book("7", "Northanger Abbey", "2"),
                new Book("8", "Dune Messiah", "1"),
                new Book("9", "Children of Dune", "1"),
                new Book("10", "Oliver Twist", "3"),
                new Book("11", "David Copperfield", "3"),
                new Book("12", "Great Expectations", "3"),
                new Book("13", "A Tale of Two Cities", "3"),
                new Book("14", "Bleak House", "3"),
                new Book("15", "Hard Times", "3"),
                new Book("16", "Animal Farm", "4"),
                new Book("17", "Nineteen Eighty-Four", "4"),
                new Book("18", "Homage to Catalonia", "4"),
                new Book("19", "The Hobbit", "5"),
                new Book("20", "The Fellowship of the Ring", "5"),
                new Book("21", "The Two Towers", "5"),
                new Book("22", "The Return of the King", "5"),
                new Book("23", "Murder on the Orient Express", "6"),
                new Book("24", "The ABC Murders", "6"),
                new Book("25", "Death on the Nile", "6"),
                new Book("26", "And Then There Were None", "6"),
                new Book("27", "The Murder of Roger Ackroyd", "6"),
                new Book("28", "A Study in Scarlet", "7"),
                new Book("29", "The Sign of the Four", "7"),
                new Book("30", "The Hound of the Baskervilles", "7"),
                new Book("31", "The Valley of Fear", "7"),
                new Book("32", "Crime and Punishment", "8"),
                new Book("33", "The Idiot", "8"),
                new Book("34", "Demons", "8"),
                new Book("35", "The Brothers Karamazov", "8"),
                new Book("36", "War and Peace", "9"),
                new Book("37", "Anna Karenina", "9"),
                new Book("38", "Resurrection", "9"),
                new Book("39", "The Adventures of Tom Sawyer", "10"),
                new Book("40", "Adventures of Huckleberry Finn", "10"),
                new Book("41", "The Prince and the Pauper", "10"),
                new Book("42", "Journey to the Center of the Earth", "11"),
                new Book("43", "Twenty Thousand Leagues Under the Seas", "11"),
                new Book("44", "Around the World in Eighty Days", "11"),
                new Book("45", "The Time Machine", "12"),
                new Book("46", "The Island of Doctor Moreau", "12"),
                new Book("47", "The Invisible Man", "12"),
                new Book("48", "The War of the Worlds", "12"),
                new Book("49", "Frankenstein", "13"),
                new Book("50", "The Last Man", "13"),
                new Book("51", "Jane Eyre", "14"),
                new Book("52", "Villette", "14"),
                new Book("53", "Wuthering Heights", "15"),
                new Book("54", "Mrs Dalloway", "16"),
                new Book("55", "To the Lighthouse", "16"),
                new Book("56", "Orlando", "16"),
                new Book("57", "The Sun Also Rises", "17"),
                new Book("58", "A Farewell to Arms", "17"),
                new Book("59", "The Old Man and the Sea", "17"),
                new Book("60", "This Side of Paradise", "18"),
                new Book("61", "The Great Gatsby", "18"),
                new Book("62", "Tender Is the Night", "18"),
                new Book("63", "Of Mice and Men", "19"),
                new Book("64", "The Grapes of Wrath", "19"),
                new Book("65", "East of Eden", "19"),
                new Book("66", "Swami and Friends", "20"),
                new Book("67", "The English Teacher", "20"),
                new Book("68", "The Guide", "20"),
                new Book("69", "Gora", "21"),
                new Book("70", "The Home and the World", "21"),
                new Book("71", "Gitanjali", "21"),
                new Book("72", "Midnight's Children", "22"),
                new Book("73", "The Satanic Verses", "22"),
                new Book("74", "Foundation", "23"),
                new Book("75", "Foundation and Empire", "23"),
                new Book("76", "Second Foundation", "23"),
                new Book("77", "I, Robot", "23"),
                new Book("78", "Childhood's End", "24"),
                new Book("79", "Rendezvous with Rama", "24"),
                new Book("80", "A Wizard of Earthsea", "25"),
                new Book("81", "The Left Hand of Darkness", "25"),
                new Book("82", "The Dispossessed", "25"),
                new Book("83", "One Hundred Years of Solitude", "26"),
                new Book("84", "Love in the Time of Cholera", "26"),
                new Book("85", "To Kill a Mockingbird", "27"),
                new Book("86", "Brave New World", "28"),
                new Book("87", "Fahrenheit 451", "29"),
                new Book("88", "The Martian Chronicles", "29"),
                new Book("89", "The Picture of Dorian Gray", "30"),
                new Book("90", "Dracula", "31"),
                new Book("91", "Moby-Dick", "32"),
                new Book("92", "The Trial", "33"),
                new Book("93", "The Castle", "33"),
                new Book("94", "Little Dorrit", "3"),
                new Book("95", "Our Mutual Friend", "3"),
                new Book("96", "Burmese Days", "4"),
                new Book("97", "Coming Up for Air", "4"),
                new Book("98", "The Mysterious Island", "11"),
                new Book("99", "Hadji Murat", "9"),
                new Book("100", "The Waves", "16"));


    public List<Book> books() {
        return books;
    }

    public Optional<Book> book(String id) {
        return books.stream().filter(b -> b.id().equals(id)).findFirst();
    }

    public Optional<Author> author(String id) {
        return authors.stream().filter(a -> a.id().equals(id)).findFirst();
    }

    public List<Book> booksBy(String authorId) {
        return books.stream().filter(b -> b.authorId().equals(authorId)).toList();
    }
}
