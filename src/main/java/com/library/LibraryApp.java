package com.library;

public class LibraryApp {

    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book(101, "Java Programming", "James Gosling");
        Book b2 = new Book(102, "Python Basics", "Guido van Rossum");
        Book b3 = new Book(103, "Data Structures", "Mark Allen");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        System.out.println("\n------ BOOK LIST ------");
        library.viewBooks();

        System.out.println("\nSearching Book...");
        library.searchBook(102);

        System.out.println("\nIssuing Book...");
        library.issueBook(102);

        System.out.println("\nBook Details After Issue:");
        library.searchBook(102);

        System.out.println("\nReturning Book...");
        library.returnBook(102);

        System.out.println("\nBook Details After Return:");
        library.searchBook(102);

        System.out.println("\nDeleting Book...");
        library.deleteBook(103);

        System.out.println("\nBook List After Delete:");
        library.viewBooks();
    }
}