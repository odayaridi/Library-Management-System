/**
 * Library Project
 *
 * @DVD/DVD.java
 *
 * Date 30/04/2024
 *
 * Author: Oday Aridi
 *
 * This class represents a DVD item having:
 *
 * Serial number,
 * title, author ,publisher, genre, the cost of the dvd item , sizeinMB
 * status ,whether the item is occupied,reserved, or available for rent,
 * and the date
 *
 * Child class for the library item class
 *
 */

 import java.util.Date;

 public class DVD extends LibraryItem {
 
     private static double DVD_COST = 5; // represents the cost of the DVD item
     private double sizeInMB; // represents the size of the DVD item in MB
 
     /**
      * This is a no-arg constructor that calls the all-arg constructor and sets
      * all the fields to their default values.
      *
      * The default values:
      * title,author,publisher, and genre: empty String
      * size and serial number: 0
      * status: empty character
      * dateAvailable: null
      */
     public DVD() {
         this(0, "", "", "", '\u0000', "", new Date(), 0);
     }
 
     /**
      * This constructor calls the All-arg constructor and gives it the given
      * values of title, author, publisher, status, genre, and size in Mb
      * to create a new DVD object.
      */
     public DVD(String title, String author, String publisher, char status, String genre, double sizeInMB) {
         this(0, title, author, publisher, status, genre, new Date(), sizeInMB);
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
      * @param sizeInMB     Size of the DVD item in MB
      */
     public DVD(long serialNumber, String title, String author, String publisher, char status, String genre, Date dateAvailable, double sizeInMB) {
         super(serialNumber, title, author, publisher, status, genre, dateAvailable);
         setSizeInMB(sizeInMB);
     }
 
     // Setters
     // Setter to set the size of the DVD item
     public void setSizeInMB(double sizeInMB) {
         // Validate and set the size of the DVD
         if (sizeInMB > 0)
             this.sizeInMB = sizeInMB;
         else
             sizeInMB = 0; // Set to default if input is less than or equal to 0
     }
 
     // Setter to set the cost of the DVD item
     public static void setDvdCost(double DVD_COST) {
         // Validate the input and update the DVD_COST
         if (DVD_COST >= 0)
             DVD.DVD_COST = DVD_COST;
         else
             DVD_COST = 5; // Set to default if input is less than 5
     }
 
     // Getters
     // Getter to get the size of the DVD item in MB
     public double getSizeInMB() {
         return sizeInMB;
     }
 
     // Getter to get the cost of the DVD item
     public static double getDvdCost() {
         return DVD_COST;
     }
 
     // Getter to get the price of the DVD
     public double getPrice() {
         return DVD_COST;
     }
 
     /**
      * A toString Method
      * Overrides the LibraryItem.toString() method.
      * Returns a String representation of the DVD instance, according to
      * the following format:
      * "
      * DVD:
      * SN:[serialNumber]
      * [title][[genre]]
      * by [author] published by[ publisher]
      * is [reference / available / is on loan available on
      * [dateAvailable] ]
      * DVD size: [sizeInMB]MB
      *"
      *
      * @return a string holding the required information
      */
     @Override
     public String toString() {
         return "DVD: " + super.toString() + "\nDVD size: " + sizeInMB + "MB";
     }
 }