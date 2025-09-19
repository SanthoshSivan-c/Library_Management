package Libray;

import java.io.*;
import java.util.*;

public class Library {
    private ArrayList<Book> books = new ArrayList<Book>();
    private final String FILE_NAME = "books.txt";

    public Library() {
        loadBooks();
    }

    // Add new book
    public void addBook(Book book) {
        books.add(book);
        saveBooks();
        System.out.println("Book added successfully!");
    }

    // Remove book
    public void removeBook(int id) {
        boolean found = false;
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                books.remove(i);
                found = true;
                break;
            }
        }
        if (found) {
            saveBooks();
            System.out.println("Book removed successfully!");
        } else {
            System.out.println("Book not found!");
        }
    }

    // Issue book
    public void issueBook(int id) {
        boolean found = false;
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.getId() == id && !b.isIssued()) {
                b.setIssued(true);
                found = true;
                break;
            }
        }
        if (found) {
            saveBooks();
            System.out.println("Book issued successfully!");
        } else {
            System.out.println("Book not found or already issued!");
        }
    }

    // Return book
    public void returnBook(int id) {
        boolean found = false;
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.getId() == id && b.isIssued()) {
                b.setIssued(false);
                found = true;
                break;
            }
        }
        if (found) {
            saveBooks();
            System.out.println("Book returned successfully!");
        } else {
            System.out.println("Book not found or not issued!");
        }
    }

    // Search by title
    public void searchBook(String title) {
        boolean found = false;
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.getTitle().equalsIgnoreCase(title)) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Book not found!");
        }
    }

    // View all books
    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        for (int i = 0; i < books.size(); i++) {
            System.out.println(books.get(i));
        }
    }

    // Save books to file
    private void saveBooks() {
        try {
            FileWriter fw = new FileWriter(FILE_NAME);
            for (int i = 0; i < books.size(); i++) {
                Book b = books.get(i);
                fw.write(b.getId() + "," + b.getTitle() + "," + b.getAuthor() + "," + b.isIssued() + "\n");
            }
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load books from file
    private void loadBooks() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Book book = new Book(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Boolean.parseBoolean(data[3])
                );
                books.add(book);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("No previous data found, starting fresh.");
        }
    }
}

