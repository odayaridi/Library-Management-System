/**
 * Library Project
 *
 * LibraryItem/LibraryItem.java (Parent class)
 *
 * Date 30/04/2024
 *
 * Author: Oday Aridi
 *
 * This class represents the library item class having:
 *
 * Serial number,
 * title, author ,publisher, genre, the cost of the dvd item
 * status ,whether the item is occupied,reserved, or available for rent,
 * the date , and an arrayList of the pastOwners
 *
 */

 import java.util.Date;
 import java.util.ArrayList;
 import java.util.Calendar;
 
 public class LibraryItem {
     private static double GENERAL_COST = 0; // represents the general of the library items
     private long serialNumber; // represents the serial number of the library item
     private String title; // represents the title of the library item
     private String author; // represents the author of the library item
     private String publisher; // represents the publisher of the library item
     private String genre; // represents the genre of the library item
     private char status; // represents the status of the library item
     private Date dateAvailable; // represents the date of creation of the library item
     private ArrayList<Person> pastOwners; // represents a list of the people owning library items
 
     /**
      * This is a no-arg constructor that calls the all-arg constructor and sets
      * all the fields to their default values.
      *
      * The default values:
      * title,author,publisher, and genre: empty String
      * serial number: 0
      * status: empty character
      * dateAvailable: null
      */
     public LibraryItem() {
         this(0, "", "", "", '\u0000', "", new Date());
     }
 
     /**
      * This constructor calls the All-arg constructor and gives it the given
      * values of sender and receiver names, receiver postal code of the
      * library item to create a new object
      *
      * @param title    Title of the DVD item
      * @param author   Author of the DVD item
      * @param publisher    Publisher of the DVD item
      * @param status   Status of the DVD item
      * @param genre    Genre of the DVD item
      */
     public LibraryItem(String title, String author, String publisher, char status, String genre) {
         this(0, title, author, publisher, status, genre, new Date());
     }
 
     /**
      * All-arg Constructor that creates an object with the given
      * serialNumber, title, author, publisher, status, genre through the setters, date and pastOwners
      *
      * @param serialNumber    Serial number of the Library item
      * @param title   Title of the Library item
      * @param author  Author of the Library item
      * @param publisher    Publisher of the Library item
      * @param status  Status of the Library item
      * @param genre   Genre of the Library item
      * @param dateAvailable    date of creation of the library item
      */
     public LibraryItem(long serialNumber, String title, String author, String publisher, char status, String genre, Date dateAvailable) {
         setSerialNumber(serialNumber);
         setTitle(title);
         setAuthor(author);
         setPublisher(publisher);
         setGenre(genre);
         setStatus(status);
         pastOwners = new ArrayList<>();
     }
 
     // Setters
     // Setter to set the general cost of a library item
     public static void setGeneralCost(double GENERAL_COST) {
         LibraryItem.GENERAL_COST = GENERAL_COST;
     }
 
     // Setter to set the serialNumber of a library item
     public void setSerialNumber(long serialNumber) {
         long sn = serialNumber;
 
         do {
             if (sn < 10000000000L || sn > 99999999999L) {
                 System.out.println("Invalid input! ");
                 System.out.println("Serial number must be of 11 digits!");
                 System.out.println("Enter the serial number again!");
             } else
                 break;
         } while (true);
         // Extracting individual components of the serial number
         int second = (int) (sn % 100); // Extracting the second
         sn /= 100; // Remove the extracted second
 
         int minute = (int) (sn % 100); // Extracting the minute
         sn /= 100; // Remove the extracted minute
 
         int hour = (int) (sn % 100); // Extracting the hour
         sn /= 100; // Remove the extracted hour
 
         int day = (int) (sn % 100); // Extracting the day
         sn /= 100; // Remove the extracted day
 
         int month = (int) (sn % 100); // Extracting the month
         sn /= 100; // Remove the extracted month
 
         int year = (int) (sn % 10); // Extracting the year
 
         if ((year >= 0 && year <= 9) &&
                 (month >= 1 && month <= 12) &&
                 (day >= 1 && day <= 31) &&
                 (hour >= 0 && hour <= 23) &&
                 (minute >= 0 && minute <= 59) &&
                 (second >= 0 && second <= 59)) {
             // All digits are valid, so set the serial number
             this.serialNumber = serialNumber;
         } else {
             serialNumber = 0;
             System.out.println("Serial number is set to 0");
             System.out.println("You have a logical mistake while entering the timestamp of the serial number");
         }
 
     }
 
     // Setter to set the title of a library item
     public void setTitle(String title) {
         this.title = title;
     }
 
     // Setter to set the author of a library item
     public void setAuthor(String author) {
         this.author = author;
     }
 
     // Setter to set the publisher of a library item
     public void setPublisher(String publisher) {
         this.publisher = publisher;
     }
 
     // Setter to set the genre of a library item
     public void setGenre(String genre) {
         this.genre = genre;
     }
 
     // Setter to set the status of a library item
     public void setStatus(char status) {
         if (status == 'o' || status == 'a' || status == 'r')
             this.status = status;
         else
             status = '\u0000';
     }
 
     // Getters
     // Getter to get the general cost of a library item
     public static double getGeneralCost() {
         return GENERAL_COST;
     }
 
     // Getter to get the serialNumber of a library item
     public long getSerialNumber() {
         return serialNumber;
     }
 
     // Getter to get the title of a library item
     public String getTitle() {
         return title;
     }
 
     // Getter to get the author of a library item
     public String getAuthor() {
         return author;
     }
 
     // Getter to get the Publisher of a library item
     public String getPublisher() {
         return publisher;
     }
 
     // Getter to get the genre of a library item
     public String getGenre() {
         return genre;
     }
 
     // Getter to get the status of a library item
     public char getStatus() {
         return status;
     }
 
     // Getter to get the array list of the pastOwners
     public ArrayList<Person> getPastOwners() {
         return pastOwners;
     }
 
     // Getter to get the date of a library item
     public Date getDateAvailable() {
         return dateAvailable;
     }
 
     // Getter to get the price of a library item
     public double getPrice() {
         return GENERAL_COST;
     }
 
     //This method sets the dateAvailable property based on the status value.
     // If status is available, it assigns the current date; if occupied, it sets dateAvailable three months ahead.
     public void setRegistration() {
         if (status == 'a') {
             dateAvailable = new Date();
         }
         else if (status == 'o') {
             Calendar calendar = Calendar.getInstance();
             calendar.setTime(new Date());
             calendar.add(Calendar.MONTH, 3);
             dateAvailable = calendar.getTime();
         }
     }
 
     public int getRemainingDays() {
         long currentTime = new Date().getTime();
         long difference = this.dateAvailable.getTime() - currentTime;
         return (int) (difference / (24 * 60 * 60 * 1000));
     }
 
     /**
      * A toString Method
      * Returns a string according to
      * the following format(it varies according to the
      * status):
      * "
      * SN:[serialNumber]
      * [title][[genre]]
      * by [author] published by[ publisher]
      * is [reference / available / is on loan available on
      * [dateAvailable] ]
      * "
      *
      * @return a string representation of the Library item instance
      */
     public String toString() {
         String s = "\nSN:" + serialNumber + "\n" + title + "[" + genre + "]" + "\nby " + author +
                 " published by " + publisher + "\nis ";
         if (status == 'r') {
             s += "a reference item";
         } else if (status == 'a') {
             s += "available";
         } else if (status == 'o') {
             s += "on loan, available on " + dateAvailable.toString();
         }
         return s;
     }
 }