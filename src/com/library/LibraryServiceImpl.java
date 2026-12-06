package com.library;

import java.util.Scanner;

public class LibraryServiceImpl implements LibraryService {

    Scanner sc = new Scanner(System.in);

    Book[] books = new Book[100];

    int count = 0;

    // 1. Add Book
    @Override
    public void addBook() {

        if (count == books.length) {
            System.out.println("Library is Full!");
            return;
        }

        System.out.println("Enter Book ID:");
        int id = sc.nextInt();

        // Check Duplicate Book ID
        for (int i = 0; i < count; i++) {

            if (books[i].getBookId() == id) {
                System.out.println("Book ID Already Exists!");
                return;
            }
        }

        sc.nextLine();

        System.out.println("Enter Book Name:");
        String name = sc.nextLine();

        System.out.println("Enter Author Name:");
        String author = sc.nextLine();

        System.out.println("Enter Book Price:");
        double price = sc.nextDouble();

        System.out.println("Enter Published Year:");
        int year = sc.nextInt();

        books[count] = new Book(id, name, author, price, year);

        count++;

        System.out.println("Book Added Successfully!");
    }

    // 2. Search Book
    @Override
    public void searchBook() {

        System.out.println("Enter Book ID to Search:");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {

            if (books[i].getBookId() == id) {

                System.out.println("Book Found!");

                books[i].displayBook();

                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // 3. Update Book
    @Override
    public void updateBook() {

        System.out.println("Enter Book ID to Update:");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {

            if (books[i].getBookId() == id) {

                sc.nextLine();

                System.out.println("Enter New Book Name:");
                String name = sc.nextLine();

                System.out.println("Enter New Author Name:");
                String author = sc.nextLine();

                System.out.println("Enter New Price:");
                double price = sc.nextDouble();

                System.out.println("Enter New Published Year:");
                int year = sc.nextInt();

                books[i].setBookName(name);
                books[i].setAuthor(author);
                books[i].setPrice(price);
                books[i].setYear(year);

                System.out.println("Book Updated Successfully!");

                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // 4. Delete Book
    @Override
    public void deleteBook() {

        System.out.println("Enter Book ID to Delete:");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {

            if (books[i].getBookId() == id) {

                for (int j = i; j < count - 1; j++) {

                    books[j] = books[j + 1];
                }

                books[count - 1] = null;

                count--;

                System.out.println("Book Deleted Successfully!");

                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // 5. Display All Books
    @Override
    public void displayAllBooks() {

        if (count == 0) {

            System.out.println("No Books Available!");

            return;
        }

        System.out.println("===== ALL BOOK DETAILS =====");

        for (int i = 0; i < count; i++) {

            books[i].displayBook();
        }

        System.out.println("Total Books: " + count);
    }
}