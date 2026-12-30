package com.hitms.lms;
import com.hitms.lms.service.LibraryService;
import com.hitms.lms.util.LibraryUtils;
import java.time.LocalDate;
public class Main {
public static void main(String[] args) {
  // Library service demonstration
  LibraryService library = new LibraryService();
  library.addBook("The Great Gatsby");
  library.addBook("Clean Code");
  library.addBook("Java Programming");
  library.displayBooks();
  System.out.println();
  library.issueBook("Clean Code");
  System.out.println();
  library.displayBooks();
  System.out.println();
  library.returnBook("Clean Code");
  System.out.println();
  library.displayBooks();
  // Utility methods demonstration
  System.out.println();
  System.out.println("Formatted Title: "
       + LibraryUtils.formatTitle(" software construction lab "));
        System.out.println("Days Between: "
            + LibraryUtils.daysBetween(
                  LocalDate.of(2026, 1, 1),
                  LocalDate.of(2026, 1, 15)
            ));
    }
}
