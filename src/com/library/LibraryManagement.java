package com.library;

public class LibraryManagement {

    public static void main(String[] args) {

        LibraryServiceImpl service = new LibraryServiceImpl();

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("      LIBRARY MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Add Book");
            System.out.println("2. Search Book");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Display All Books");
            System.out.println("6. Exit");

            System.out.println("======================================");
            System.out.print("Enter Your Choice: ");

            choice = service.sc.nextInt();

            switch (choice) {

                case 1:
                    service.addBook();
                    break;

                case 2:
                    service.searchBook();
                    break;

                case 3:
                    service.updateBook();
                    break;

                case 4:
                    service.deleteBook();
                    break;

                case 5:
                    service.displayAllBooks();
                    break;

                case 6:
                    System.out.println("Thank You for Using Library Management System!");
                    break;

                default:
                    System.out.println("Invalid Choice! Please Try Again.");
            }

        } while (choice != 6);

        service.sc.close();
    }
}