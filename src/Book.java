/**
 * Library Project
 *
 * @Book/Book.java
 *
 * Date 30/04/2024
 *
 * Author: Oday Aridi
 *
 * This class represents a Book item having:
 *
 * Serial number,
 * title, author ,publisher, genre, the cost of the book item , number of pages in the book
 * status ,whether the item is occupied,reserved, or available for rent,
 * and the date
 *
 * Child class for the library item class
 *
 */

 import java.util.Date;

 public class Book extends LibraryItem {
     private static double BOOK_COST = 8.0; // represents the cost of the Book item
     private int numberOfPages; // represents the number of the pages of the DVD item
 
     /**
      * This is a no-arg constructor that calls the all-arg constructor and sets
      * all the fields to their default values.
      *
      * The default values:
      * title,author,publisher, and genre: empty String
      * numberOfPages and serial number: 0
      * status: empty character
      * dateAvailable: null
      */
     public Book() {
         this(0, "", "", "", '\u0000', "", new Date(), 0);
     }
 
     /**
      * This constructor calls the All-arg constructor and gives it the given
      * values of title, author, publisher, status, genre, and number of pages
      * to create a new Book object.
      */
     public Book(String title, String author, String publisher, char status, String genre, int numberOfPages) {
         this(0, title, author, publisher, status, genre, new Date(), numberOfPages);
     }
 
     /**
      * This is the all-arg constructor that creates an object with the given
      * title, author, publisher, status, genre, and size in Mb
      *
      * This constructor calls the setter for size and set its value
      *
      * @param serialNumber Serial number of the DVD item
      * @param title        Title of the DVD item
      * @param author       Author of the DVD item
      * @param publisher    Publisher of the DVD item
      * @param status       Status of the DVD item
      * @param genre        Genre of the DVD item
      * @param numberOfPages      Size of the DVD item in MB
      */
     public Book(long serialNumber, String title, String author, String publisher, char status, String genre, Date dateAvailable, int numberOfPages) {
         super(serialNumber, title, author, publisher, status, genre, dateAvailable);
         setNumberOfPages(numberOfPages);
     }
 
     // Setters
     // Setter to set the book cost
     public static void setBookCost(double BOOK_COST) {
         // Validate the input and update the BOOK_COST
         if (BOOK_COST >= 0)
             Book.BOOK_COST = BOOK_COST;
         else
             BOOK_COST = 8; // Set to default if input is less than 8
     }
 
     // Setter to set the number of pages of the book item
     public void setNumberOfPages(int numberOfPages) {
         // Validate and set the number of pages
         if (numberOfPages > 0)
             this.numberOfPages = numberOfPages;
         else
             numberOfPages = 0; // Set to default if input is less than or equal to 0
     }
 
     // Getters
     // Getter to get the cost of the book item
     public static double getBookCost() {
         return BOOK_COST;
     }
 
     // Getter to get the number of pages of the book item
     public int getNumberOfPages() {
         return numberOfPages;
     }
 
     /**
      * A toString Method
      * Overrides the LibraryItem.toString() method.
      * Returns a String representation of the DVD Book, according to
      * the following format:
      * "
      * Book:
      * SN:[serialNumber]
      * [title][[genre]]
      * by [author] published by[ publisher]
      * is [reference / available / is on loan available on
      * [dateAvailable] ]
      * Number of pages: [numberOfPages]
      * "
      *
      * @return a string holding the required information
      */
     @Override
     public String toString() {
         String s = "Book:\n" + super.toString() + "\nNumber of pages: " + numberOfPages;
         return s;
     }
 }