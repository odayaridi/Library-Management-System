/**
 * Library Project
 *
 * Main/Main.java (Main class)
 *
 * Date 30/04/2024
 *
 * Author: Oday Aridi
 *
 * This class represents the Main item class having:
 *
 * Serial number,
 * title, author ,publisher, genre, the cost of the dvd item
 * status ,whether the item is occupied,reserved, or available for rent,
 * the date , and an arrayList of the pastOwners
 *
 */

 import java.util.*;
 import java.io.*;
 public class Main {
 
     public static Scanner input = new Scanner(System.in);
 
     public static void main(String[] args) {
         ArrayList<LibraryItem> myItems = new ArrayList<>();
         ArrayList<Person> myMembers = new ArrayList<>();
         char type,status,ch,gender;
         int size,nbOfPages,age;
         String title,authorName,genre,publisher,id,address,phNumber,memberName;
         double balance;
         long serialNumber;
         boolean found,exit = false;
         Date date;
         LibraryItem itemcheck;
         Person memberCheck;
 
         //Some variables for generating the serial Number
         long day,month,minute,hour,second,yearLastDigit,year;
 
         try {
             LoadFromFiles(myMembers, myItems);
         } catch (FileNotFoundException e) {
             throw new RuntimeException(e);
         }
 
         while (true) {
             System.out.println("\n\n***********\n\n");
             int choice = getChoice();
             switch (choice) {
                 case 1:
                     System.out.println("Enter the new item information:");
                     System.out.println("---------------------------------");
                     do {
                         System.out.print("What is the type of the new item [B] Book or [D] DVD? ");
                         type = input.next().charAt(0);
                         type = Character.toUpperCase(type);
                         input.nextLine();
                         if (type != 'B' && type != 'D') {
                             System.out.println("Invalid input! Please enter either 'B' or 'D'.");
                         }
                     } while (type != 'B' && type != 'D');
 
                     if (type == 'B') {
                         System.out.print("Enter the Book title : ");
                         title = input.nextLine();
                         System.out.print("Enter the author name : ");
                         authorName = input.nextLine();
                         System.out.print("Enter the publisher : ");
                         publisher = input.nextLine();
                         do {
                             System.out.print("Enter the status [a] for available or [r] for reference : ");
                             status = input.next().charAt(0);
                             status = Character.toLowerCase(status);
                             if (status == 'r' || status == 'a')
                                 break;
                             else
                                 System.out.println("Invalid input!");
                         } while (status != 'r' && status != 'a');
                         input.nextLine();
                         System.out.print("Enter the book's genre : ");
                         genre = input.nextLine();
                         do {
                             System.out.print("Enter the number of pages : ");
                             nbOfPages = input.nextInt();
                             if (nbOfPages >= 0)
                                 break;
                             else
                                 System.out.println("The input cannot be negative! ");
                         } while (nbOfPages < 0);
                         date = new Date();
                         yearLastDigit = date.getYear() % 10;
                         month = date.getMonth() + 1;
                         day = date.getDate();
                         hour = date.getHours();
                         minute = date.getMinutes();
                         second = date.getSeconds();
                         serialNumber = ((((((yearLastDigit * 100) + month) * 100 + day) * 100 + hour) * 100 + minute) * 100 + second);
                         myItems.add(new Book(serialNumber, title, authorName, publisher, status, genre, date, nbOfPages));
                         System.out.println("\nNew Book added correctly.");
                         System.out.println("The serial number of the " + title  +" Book is: " + serialNumber);
                         break;
                     } else if (type == 'D') {
                         System.out.print("Enter the DVD's title: ");
                         title = input.nextLine();
                         System.out.print("Enter the director name: ");
                         authorName = input.nextLine();
                         System.out.print("Enter the producer name: ");
                         publisher = input.nextLine();
                         do {
                             System.out.print("Enter the status [a] for available or [r] for reference : ");
                             status = input.next().charAt(0);
                             status = Character.toLowerCase(status);
                             if (status == 'r' || status == 'a')
                                 break;
                             else
                                 System.out.println("Invalid input!");
                         } while (status != 'r' && status != 'a');
                         input.nextLine();
                         System.out.print("Enter the DVD's genre: ");
                         genre = input.nextLine();
                         do {
                             System.out.print("Enter the DVD's size in MB: ");
                             size = input.nextInt();
                             if (size >= 0)
                                 break;
                             else
                                 System.out.println("The input can not be negative! ");
                         } while (size < 0);
                         date = new Date();
                         yearLastDigit = date.getYear() % 10;
                         month = date.getMonth() + 1;
                         day = date.getDate();
                         hour = date.getHours();
                         minute = date.getMinutes();
                         second = date.getSeconds();
                         serialNumber = ((((((yearLastDigit * 100) + month) * 100 + day) * 100 + hour) * 100 + minute) * 100 + second);
                         myItems.add(new DVD(serialNumber, title, authorName, publisher, status, genre, date, size));
                         System.out.println("\nNew DVD added correctly.");
                         System.out.println("The serial number of the " + title  +" DVD is: " + serialNumber);
                     }
                     break;
                 case 2:
                     char option;
                     System.out.println("\nModifying an item:");
                     do {
                         System.out.print("Enter the serial number of the item you want to modify: ");
                         serialNumber = input.nextLong();
                         itemcheck = searchItemBySerialNb(serialNumber, myItems);
                         if (itemcheck == null)
                             System.out.println("Item to be modified is not found, repeat the process\n");
                     } while (itemcheck == null);
                     do{
 
                         do {
                             System.out.println("Choose [A] for updating the author name ");
                             System.out.println("Choose [P] for updating the publisher name ");
                             System.out.println("Choose [S] for updating the status ");
                             System.out.println("Choose [G] for updating the genre\n ");
                             System.out.println("Enter your choice");
 
                             option = input.next().charAt(0);
                             option = Character.toUpperCase(option);
 
                         }while(option != 'A' && option != 'P' && option != 'S' && option != 'G' );
                         input.nextLine();
 
                         if (option == 'A' ) {
                             System.out.println("Enter the new author name: ");
                             authorName = input.nextLine();
                             itemcheck.setAuthor(authorName);
                         } else if (option == 'P') {
                             System.out.println("Enter the new publisher name: ");
                             publisher = input.nextLine();
                             itemcheck.setPublisher(publisher);
                         } else if (option == 'S' ) {
                             do {
                                 System.out.println("Enter the new status: ");
                                 status = input.next().charAt(0);
                                 input.nextLine(); // Consume the newline character
                                 if (status == 'r' || status == 'o' || status == 'a') {
                                     itemcheck.setStatus(status);
                                     break;
                                 } else
                                     System.out.println("Invalid input! Choose r, o, or a ");
                             } while (true);
                         } else if (option == 'G' ) {
                             System.out.println("Enter the new genre: ");
                             genre = input.nextLine();
                             itemcheck.setGenre(genre);
                         }
 
                         System.out.println("Modification Successful!");
                         System.out.println("Do you want to continue modification? Yes[Y] or No[N]?");
                         ch = input.next().charAt(0);
                         input.nextLine();
 
                     } while (ch == 'Y' || ch == 'y');
                     break;
 
                 case 3:
                     System.out.println("\nDeleting an item: ");
                         System.out.print("Enter the serial number of the item you want to delete: ");
                         serialNumber = input.nextLong();
                         input.nextLine();
                         itemcheck = searchItemBySerialNb(serialNumber, myItems);
                         if (itemcheck != null) {
                             myItems.remove(itemcheck);
                             System.out.println("Item has been deleted successfully");
                         } else {
                             System.out.println("Item to be deleted is not found");
                         }
                     break;
                 case 4:
                     do {
                         System.out.println("Adding a new member.Enter the new member information:");
                         System.out.print("Choose [s] for student and [c] for civilian: ");
                         ch = input.next().charAt(0);
                         ch = Character.toLowerCase(ch);
                         if (ch == 's' || ch == 'c')
                             break;
                         else
                             System.out.println("Invalid input\n");
                     } while (ch != 's' && ch != 'c');
                     input.nextLine();
                     System.out.print("Enter the new id: ");
                     id = input.nextLine();
                     System.out.print("Enter member name: ");
                     memberName = input.nextLine();
                     System.out.print("Enter the address: ");
                     address = input.nextLine();
 
                     do {
                         System.out.print("Male [M] or Female [F]: ");
                         gender = input.next().charAt(0);
                         gender=Character.toUpperCase(gender);
                         if (gender == 'M' || gender == 'F')
                             break;
                         else
                             System.out.println("Invalid input");
                     } while (true);
                     System.out.print("Enter the age: ");
                     age = input.nextInt();
                     input.nextLine();
                     do {
                         System.out.print("Enter phone number: ");
                         phNumber = input.nextLine();
                         if(checkPhoneNumber(phNumber)){
                             break;
                         } else {
                             System.out.println("Invalid Input! Phone Number must be in one of the following formats: dd-dddddd or +ddd-dd-dddddd");
                             System.out.println("Repeat the process again\n");
                         }
                     } while (true);
                     if (ch == 's')
                         myMembers.add(new Student(memberName, address, gender, age, phNumber, id));
                     else if(ch== 'c'){
                         System.out.print("Enter the initial balance: ");
                         balance = input.nextDouble();
                         myMembers.add(new Civilian(memberName,address,gender,age,phNumber,id,balance));
                     }
                     System.out.println("New Member added successfully");
                     break;
                 case 5:
                     System.out.println("\nModifying a member info");
                     do {
                         System.out.print("Enter your id: ");
                         id = input.nextLine();
                         memberCheck = searchMemberById(id, myMembers);
                         if (memberCheck != null)
                             break;
                         else
                             System.out.println("Member does not exist, repeat the process!");
                     } while (true);
                     do {
                         do {
                             System.out.println("Choose [M] for modifying the member name");
                             System.out.println("Choose [G] for modifying the gender");
                             System.out.println("Choose [D] for modifying the address");
                             System.out.println("Choose [A] for modifying the age");
                             System.out.println("Choose [P] for modifying the phone number");
                             System.out.println("Enter your choice");
                             ch = input.next().charAt(0);
                             ch = Character.toUpperCase(ch);
                         } while (ch != 'A' && ch != 'P' && ch != 'D' && ch != 'G' && ch != 'M');
                         input.nextLine();
                         if (ch == 'M') {
                             System.out.print("Enter the modified name: ");
                             memberName = input.nextLine();
                             memberCheck.setName(memberName);
                         } else if (ch == 'G') {
                             do {
                                 System.out.print("Enter the modified gender: [M] for male or [F] for female: ");
                                 gender = input.next().charAt(0);
                                 if (gender == 'M' || gender == 'F') {
                                     memberCheck.setGender(gender);
                                     break;
                                 } else
                                     System.out.println("Invalid input");
                             } while (true);
                             input.nextLine();
                         } else if (ch == 'D') {
                             System.out.print("Enter the modified address: ");
                             address = input.nextLine();
                             memberCheck.setAddress(address);
                         } else if (ch == 'A') {
                             System.out.print("Enter the modified age: ");
                             age = input.nextInt();
                             memberCheck.setAge(age);
                             input.nextLine();
                         } else if (ch == 'P') {
                             do {
                                 System.out.print("Enter phone number: ");
                                 phNumber = input.nextLine();
                                 if(checkPhoneNumber(phNumber)){
                                     break;
                                 } else {
                                     System.out.println("Invalid Input! Phone Number must be in one of the following formats: dd-dddddd or +ddd-dd-dddddd");
                                     System.out.println("Repeat the process again\n");
                                 }
                             } while (true);
                             memberCheck.setPhoneNumber(phNumber);
                         }
                         System.out.println("Modification Successful!");
                         System.out.println("Do you want to continue modification? Yes[Y] or No[N]?");
                         ch = input.next().charAt(0);
                         input.nextLine();
                     } while (ch == 'Y' || ch == 'y');
                     break;
                 case 6:
                     System.out.println("\nDeleting a member info");
                         System.out.print("Enter your id: ");
                         id = input.nextLine();
                         memberCheck = searchMemberById(id, myMembers);
                         if (memberCheck != null) {
                             myMembers.remove(memberCheck);
                             System.out.println("Deletion Successful!");
                         }
                         else
                             System.out.println("Member does not exist!");
                     break;
                 case 7:
                     System.out.print("Enter the serial number of your item: ");
                     serialNumber = input.nextLong();
                     if (searchItemBySerialNb(serialNumber, myItems) != null) {
                         System.out.println("Your item is available in the items's list");
                     } else {
                         System.out.println("Your item is not available in the items's list");
                     }
 
                     break;
                 case 8:
                     System.out.print("Enter your id: ");
                     id = input.nextLine();
                     if (searchMemberById(id, myMembers) != null) {
                         System.out.println("You are a member in our library");
                         break;
                     }
                     else {
                         System.out.println("You are not a member in our library");
                     }
                     break;
                 case 9:
                     itemcheck = null;
                     memberCheck = null;
                     String idOrName;
                     found = false;
                     System.out.println("Borrow item:");
                     try {
                         System.out.print("Enter the item title or serial number: ");
                         serialNumber = input.nextLong();
                         input.nextLine();
                         itemcheck = searchItemBySerialNb(serialNumber, myItems);
                     } catch(InputMismatchException e){
                         title = input.nextLine();
                         for (int i = 0; i < myItems.size(); i++) {
                             if (myItems.get(i).getTitle().equals(title)) {
                                 itemcheck = myItems.get(i);
                                 break;
                             }
                         }
                     }
                     System.out.print("Enter the id or the name of the member: ");
                     idOrName = input.nextLine();
                     memberCheck = searchMemberById(idOrName, myMembers);
                     if (memberCheck != null ) {
                         if (memberCheck instanceof Student) {
                             Student student = (Student) memberCheck;
                             if (student.borrowItem(itemcheck)) {
                                 found = true;
                             }
                         } else if (memberCheck instanceof Civilian) {
                             Civilian civilian = (Civilian) memberCheck;
                             if (civilian.borrowItem(itemcheck)) {
                                 found = true;
                             }
                         }
                     } else {
                         for (int i = 0; i < myMembers.size(); i++) {
                             if (myMembers.get(i).getName().equals(idOrName)) {
                                 memberCheck = myMembers.get(i);
                             }
                             if (memberCheck != null ) {
                                 if (memberCheck instanceof Student) {
                                     if (((Student) memberCheck).borrowItem(itemcheck)) {
                                         found = true;
                                     }
                                 } else if (memberCheck instanceof Civilian) {
                                     if (((Civilian) memberCheck).borrowItem(itemcheck)) {
                                         found = true;
                                     }
                                 }
                             }
                         }
                     }
                     if (found) {
                         System.out.println("Item borrowed. Return date: " + itemcheck.getDateAvailable());
                     }
                     else {
                         System.out.println("Failed to borrow the item");
                     }
                     break;
                 case 10:
                     itemcheck = null;
                     memberCheck = null;
                     found = false;
                     System.out.println("Return item:");
                     System.out.println("Enter the item title or serial number: ");
                     try {
                         serialNumber = input.nextLong();
                         input.nextLine();
                         itemcheck = searchItemBySerialNb(serialNumber, myItems);
                         for (int i = 0; i < myMembers.size(); i++) {
                             if (myMembers.get(i).getBorrowedItem().contains(itemcheck)) {
                                 memberCheck = myMembers.get(i);
                             }
                             if (memberCheck != null && itemcheck != null) {
                                 if (memberCheck instanceof Student) {
                                     if (((Student) memberCheck).returnItem(itemcheck)) {
                                         found = true;
                                     }
                                 } else if (memberCheck instanceof Civilian) {
                                     if (((Civilian) memberCheck).returnItem(itemcheck)) {
                                         found = true;
                                     }
                                 }
                             }
                         }
                     } catch (InputMismatchException e) {
                         title = input.nextLine();
                         for (int i = 0; i < myItems.size(); i++) {
                             if (myItems.get(i).getTitle().equals(title)) {
                                 itemcheck = myItems.get(i);
                                 break;
                             }
                         }
                         for (int i = 0; i < myMembers.size(); i++) {
                             if (myMembers.get(i).getBorrowedItem().contains(itemcheck)) {
                                 memberCheck = myMembers.get(i);
                                 if (memberCheck instanceof Student) {
                                     if (((Student) memberCheck).returnItem(itemcheck)) {
                                         found = true;
                                     }
                                 } else if (memberCheck instanceof Civilian) {
                                     if (((Civilian) memberCheck).returnItem(itemcheck)) {
                                         found = true;
                                     }
                                 }
                                 break;
                             }
                         }
                     }
                     if (found) {
                         System.out.println("Item returned successfully. Thank you");
                     }
                     else {
                         System.out.println("Failed to return the item");
                     }
                     break;
                 case 11:
                     System.out.println("Displaying all items:");
                     System.out.println("-------------------------------\n");
                     for (int i = 0; i < myItems.size(); i++) {
                         System.out.println(myItems.get(i).toString()+"\n--------\n");
                     }
                     break;
                 case 12:
                     System.out.println("Displaying all members:");
                     System.out.println("-------------------------------\n");
                     for (int i = 0; i < myMembers.size(); i++) {
                         System.out.println(myMembers.get(i).toString()+"\n--------\n");
                     }
                     break;
                 case 13:
                     try {
                         SaveAllToFiles(myMembers, myItems);
                         System.out.println("Data saved successfully");
                     } catch (IOException e) {
                         System.out.println("Error occurred while saving data: " + e.getMessage());
                     }
                     exit = true;
                     break;
             }
             if(exit)
                 break;
         }
 
     }
 
     //A method that checks if the phone number is in the correct format
     public static boolean checkPhoneNumber(String phNumber) {
         if ((phNumber.charAt(2) == '-' && phNumber.length() == 9) ||
                 (phNumber.charAt(0) == '+' && phNumber.charAt(4) == '-' && phNumber.charAt(7) == '-' && phNumber.length() == 14)) {
                     return true;
         }
         return false;
     }
     public static void LoadFromFiles(ArrayList<Person> members, ArrayList<LibraryItem> items) throws FileNotFoundException {
         ArrayList<String> borrowed = new ArrayList<>();
         ArrayList<String> owners = new ArrayList<>();
         loadAllmembers(members, borrowed, "members.txt");
         loadAllItems(items, owners, "items.txt");
         adjustOwners(members, items, owners);
         adjustBorrowed(members, items, borrowed);
     }
 
     public static void adjustBorrowed(ArrayList<Person> members, ArrayList<LibraryItem> items, ArrayList<String> borrowed) {
         for (int i = 0; i < members.size(); i++) {
             if (borrowed.get(i) != null) {
                 String[] itemsBorrowed = borrowed.get(i).split("##");
                 for (String serial : itemsBorrowed) {
                     if (serial != null) {
                         LibraryItem item = searchItemBySerialNb(Long.parseLong(serial), items);
                         if (item != null)
                             members.get(i).getBorrowedItem().add(item);
                     }
                 }
             }
         }
     }
 
     public static void adjustOwners(ArrayList<Person> members, ArrayList<LibraryItem> items, ArrayList<String> owners) {
         for (int i = 0; i < items.size(); i++) {
             if (owners.get(i) != null) {
                 String[] oldOwners = owners.get(i).split("&&");
                 for (String id : oldOwners) {
                     if (id != null) {
                         Person member = searchMemberById(id, members);
                         if (member != null)
                             items.get(i).getPastOwners().add(member);
                     }
                 }
             }
         }
     }
 
     public static void loadAllmembers(ArrayList<Person> members, ArrayList<String> borrowed, String filePath) throws FileNotFoundException {
         File myFile = new File(filePath);
         if (!myFile.exists()) return;
 
         Scanner reader = new Scanner(myFile);
         while (reader.hasNext()) {
             String line = reader.nextLine();
             String[] tokens = line.split("&");
             if (tokens[0].equals("C")) {
                 members.add(new Civilian(tokens[1], tokens[2], tokens[3].charAt(0), Integer.parseInt(tokens[4]), tokens[5], tokens[6], Double.parseDouble(tokens[7])));
                 borrowed.add(tokens.length == 9 ? tokens[tokens.length - 1] : null);
             } else {
                 members.add(new Student(tokens[1], tokens[2], tokens[3].charAt(0), Integer.parseInt(tokens[4]), tokens[5], tokens[6]));
                 borrowed.add(tokens.length == 8 ? tokens[tokens.length - 1] : null);
             }
         }
     }
 
     public static void loadAllItems(ArrayList<LibraryItem> items, ArrayList<String> owners, String filePath) throws FileNotFoundException {
         File myFile = new File(filePath);
         if (!myFile.exists()) return;
 
         Scanner reader = new Scanner(myFile);
         while (reader.hasNext()) {
             String line = reader.nextLine();
             String[] tokens = line.split("#");
             if (tokens[0].equals("D"))
                 items.add(new DVD(Long.parseLong(tokens[1]), tokens[2], tokens[3], tokens[4], tokens[5].charAt(0),
                         tokens[6], new Date(Long.parseLong(tokens[7])), Double.parseDouble(tokens[8])));
             else
                 items.add(new Book(Long.parseLong(tokens[1]), tokens[2], tokens[3], tokens[4], tokens[5].charAt(0),
                         tokens[6], new Date(Long.parseLong(tokens[7])), Integer.parseInt(tokens[8])));
             if (tokens.length == 10) owners.add(tokens[9]);
             else owners.add(null);
         }
     }
 
     // A method that aims for searching for an item according to the serial number
     public static LibraryItem searchItemBySerialNb(long serialNb, ArrayList<LibraryItem> items) {
         LibraryItem lib = null;
         for (LibraryItem item : items) {
             if (item.getSerialNumber() == serialNb) {
                 lib = item;
                 break;
             }
         }
         return lib;
     }
 
     // A method that aims for searching for a member according to id
     public static Person searchMemberById(String id, ArrayList<Person> members) {
         int index = -1;
 
         for (int i = 0; i < members.size(); i++) {
             if (members.get(i) instanceof Civilian && ((Civilian) members.get(i)).getId().equals(id)) {
                 index = i;
                 break;
             } else if (members.get(i) instanceof Student && ((Student) members.get(i)).getStudentId().equals(id)) {
                 index = i;
                 break;
             }
         }
 
         if (index != -1)
             return members.get(index);
         return null;
     }
 
     public static int getChoice() {
         int choice = -1;
         while (choice < 0 || choice > 13) {
             System.out.println("Choose a number: ");
             System.out.println("1- add new Library Item");
             System.out.println("2- modify an item");
             System.out.println("3- delete an item");
             System.out.println("4- add new member");
             System.out.println("5- modify a member info");
             System.out.println("6- delete a member info");
             System.out.println("7- Search an item// or check availability");
             System.out.println("8- Search a member");
             System.out.println("9- Borrow an item");
             System.out.println("10- Return an item");
             System.out.println("11- Display all items");
             System.out.println("12- Display all members");
             System.out.println("13- exit");
             System.out.print("Enter your choice: ");
 
             choice = input.nextInt();
             input.nextLine();
             if (choice < 0 || choice > 13) {
                 System.out.println("Invalid choice!!");
             }
         }
         return choice;
     }
 
     public static void SaveAllToFiles(ArrayList<Person> myMembers, ArrayList<LibraryItem> myItems) throws IOException {
         PrintWriter items = new PrintWriter(new FileWriter("items.txt"));
         PrintWriter members = new PrintWriter(new FileWriter("members.txt"));
 
         String itemInfo = "";
         String memberInfo = "";
 
         for (LibraryItem item : myItems) {
             itemInfo += (item instanceof Book ? "B#" : "D#") +
                     item.getSerialNumber() + "#" +
                     item.getAuthor() + "#" +
                     item.getPublisher() + "#" +
                     item.getStatus() + "#" +
                     item.getGenre() + "#";
 
             if (item instanceof Book) {
                 itemInfo += ((Book) item).getNumberOfPages() + "#";
             } else {
                 itemInfo += ((DVD) item).getSizeInMB() + "#";
             }
 
             ArrayList<Person> pastOwners = item.getPastOwners();
             if (!pastOwners.isEmpty()) {
                 for (int j = 0; j < pastOwners.size(); j++) {
                     itemInfo += (pastOwners.get(j) instanceof Student ?
                             ((Student) pastOwners.get(j)).getStudentId() :
                             ((Civilian) pastOwners.get(j)).getId());
                     if (j < pastOwners.size() - 1) {
                         itemInfo += "&&";
                     }
                 }
             }
 
             itemInfo += "\n";
         }
 
         for (Person member : myMembers) {
             memberInfo += (member instanceof Student ? "S&" : "C&") +
                     member.getName() + "&" +
                     member.getAddress() + "&" +
                     member.getGender() + "&" +
                     member.getAge() + "&";
 
             if (member instanceof Student) {
                 memberInfo += ((Student) member).getStudentId();
             } else {
                 memberInfo += ((Civilian) member).getId() + "&" +
                         ((Civilian) member).getCurrentBal();
             }
 
             ArrayList<LibraryItem> borrowedItems = member.getBorrowedItem();
             if (!borrowedItems.isEmpty()) {
                 for (int j = 0; j < borrowedItems.size(); j++) {
                     memberInfo += borrowedItems.get(j).getSerialNumber();
                     if (j < borrowedItems.size() - 1) {
                         memberInfo += "##";
                     }
                 }
             }
             memberInfo += "\n";
         }
 
         items.print(itemInfo);
         members.print(memberInfo);
 
         members.close();
         items.close();
     }
 
 
 
 }