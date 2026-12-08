package com.LMS.Project;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BookDAO dao = new BookDAO();

        int choice;

        do {

            System.out.println("================================");
            System.out.println("     LIBRARY MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book By ID");
            System.out.println("4. Update Book Price");
            System.out.println("5. Delete Book");
            System.out.println("6. Exit");
            System.out.println("================================");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter Book ID: ");
                int bid = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter Book Title: ");
                String title = sc.nextLine();

                System.out.print("Enter Author Name: ");
                String author = sc.nextLine();

                System.out.print("Enter Book Price: ");
                double price = sc.nextDouble();

                Book book = new Book(bid, title, author, price);

                dao.addBook(book);

                break;

                case 2:
                    dao.displayAllBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int bid1 = sc.nextInt();

                    dao.searchBookById(bid1);
                    break;

                case 4: {

                    System.out.print("Enter Book ID: ");
                    int bid2 = sc.nextInt();

                    System.out.print("Enter New Price: ");
                    double price1 = sc.nextDouble();

                    dao.updateBookPrice(bid2, price1);

                    break;
                }

                case 5: {

                    System.out.print("Enter Book ID to Delete: ");
                    int bid3 = sc.nextInt();

                    dao.deleteBook(bid3);

                    break;
                }

                case 6:
                    System.out.println("Thank You! Application Closed.");
                    break;

                default:
                    System.out.println("Invalid Choice! Please Try Again.");
            }
        } while (choice != 6);

        sc.close();
    }
}