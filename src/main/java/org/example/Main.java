package org.example;

import org.example.Library.Library;
import org.example.LibraryItem.Book;
import org.example.LibraryItem.DVD;
import org.example.LibraryItem.LibraryItem;
import org.example.LibraryItem.Magazine;
import org.example.Member.Member;
import org.example.Member.Student;
import org.example.Member.Teacher;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();

    // Read Integer
    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Read Positive Integer
    private static int readPositiveInt(String message) {

        while (true) {

            int number = readInt(message);

            if (number > 0) {
                return number;
            }

            System.out.println("Number must be positive.");
        }
    }

    private static String readText(String message) {

        while (true) {

            System.out.print(message);

            String value = scanner.nextLine().trim();

            if (!value.isBlank()) {
                return value;
            }

            System.out.println("This field cannot be empty.");
        }
    }

    // Add Item
    private static void addItem() {

        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");

        int type = readInt("Choose item type: ");

        if (type < 1 || type > 3) {
            System.out.println("Invalid item type.");
            return;
        }

        int id = readPositiveInt("Enter item ID: ");

        if (library.findLibraryItem(id) != null) {
            System.out.println("Item ID already exists.");
            return;
        }

        String title = readText("Enter title: ");

        LibraryItem item;

        switch (type) {

            case 1:
                String author = readText("Enter author: ");
                item = new Book(id, title, author);
                break;

            case 2:
                int issue = readPositiveInt("Enter issue number: ");
                item = new Magazine(id, title, issue);
                break;

            default:
                int duration = readPositiveInt("Enter duration in minutes: ");
                item = new DVD(id, title, duration);
                break;
        }

        if (library.addItem(item)) {
            System.out.println("Item added successfully!");
            System.out.println(item.getSummary());
        }
    }

    private static void showMenu() {
        System.out.println("===== Bayt Al Hekma Library =====");
        System.out.println("1. Add Item");
        System.out.println("2. Register Member");
        System.out.println("3. Display Items");
        System.out.println("4. Display Members");
        System.out.println("5. Borrow Item");
        System.out.println("6. Return Item");
        System.out.println("0. Exit");
    }

    private static void registerMember() {

        System.out.println("1. Student");
        System.out.println("2. Teacher");

        int type = readInt("Choose member type: ");

        if (type < 1 || type > 2) {
            System.out.println("Invalid member type.");
            return;
        }

        int id = readPositiveInt("Enter membership ID: ");

        if (library.findMember(id) != null) {
            System.out.println("Membership ID already exists.");
            return;
        }

        String name = readText("Enter name: ");

        Member member;

        if (type == 1) {

            int grade = readInt("Enter grade (1-12): ");

            if (grade < 1 || grade > 12) {
                System.out.println("Grade must be between 1 and 12.");
                return;
            }
            String typeName = readText("Enter type name");

            member = new Student(grade, id, name, typeName);

        } else {
            String typeName = readText("Enter type name");

            String department = readText("Enter department: ");

            member = new Teacher(department, id, name, typeName);
        }

        if (library.registerMember(member)) {
            System.out.println("Member registered successfully!");
            System.out.println(member.getSummary());
        }
    }

    private static void borrowItem() {

        int memberId = readPositiveInt("Enter member ID: ");
        int itemId = readPositiveInt("Enter item ID: ");

        if (library.borrowItem(memberId, itemId)) {
            System.out.println("Item borrowed successfully!");
        }
    }

    // Return Item
    private static void returnItem() {

        int memberId = readPositiveInt("Enter member ID: ");
        int itemId = readPositiveInt("Enter item ID: ");
        int daysLate = readInt("Enter late days: ");

        if (daysLate < 0) {
            System.out.println("Late days cannot be negative.");
            return;
        }

        double fee = library.returnItem(memberId, itemId, daysLate);

        if (fee >= 0) {
            System.out.printf(
                    Locale.US,
                    "Item returned successfully! Late fee: EGP %.2f%n",
                    fee
            );
        }
    }

    static void main() {
        int choice;

        do {
            showMenu();

            choice = readInt("Choose an option: ");

            switch (choice) {

                case 1:
                    addItem();
                    break;

                case 2:
                    registerMember();
                    break;

                case 3:
                    library.displayItems();
                    break;

                case 4:
                    library.displayMembers();
                    break;

                case 5:
                    borrowItem();
                    break;

                case 6:
                    returnItem();
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid menu option.");
            }

            System.out.println();

        } while (choice != 0);

        scanner.close();

    }


}
