package com.hitms.lms.service;
import java.util.ArrayList;
import java.util.List;
public class LibraryService {
  private final List<String> books = new ArrayList<>();
  // Add a book to the library
  public void addBook(String title) {
      books.add(title);
      System.out.println("Book added: " + title);
  }
  // Issue a book
  public boolean issueBook(String title) {
      if (books.contains(title)) {
          books.remove(title);
          System.out.println("Book issued: " + title);
          return true;
      }
      System.out.println("Book not available: " + title);
      return false;
  }
  // Return a book
  public void returnBook(String title) {
       books.add(title);
       System.out.println("Book returned: " + title);
  }
  // Display available books
  public void displayBooks() {
       System.out.println("Available Books:");
       if (books.isEmpty()) {
           System.out.println("No books available.");
       } else {
           for (String book : books) {
               System.out.println("- " + book);
           }
       }
  }}
