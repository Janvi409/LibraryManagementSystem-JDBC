package com.library;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryDAO dao = new LibraryDAO();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter title: ");
                    String t = sc.nextLine();
                    System.out.print("Enter author: ");
                    String a = sc.nextLine();
                    dao.addBook(t, a);
                }
                case 2 -> dao.viewBooks();
                case 3 -> {
                    System.out.print("Enter book ID: ");
                    dao.issueBook(sc.nextInt());
                }
                case 4 -> {
                    System.out.print("Enter book ID: ");
                    dao.returnBook(sc.nextInt());
                }
                case 5 -> {
                    System.out.print("Enter book ID: ");
                    dao.deleteBook(sc.nextInt());
                }
                case 6 -> System.out.println("Bye!");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }
}
