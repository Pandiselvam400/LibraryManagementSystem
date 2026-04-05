package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookDAO bookDAO = new BookDAO();
        MemberDAO memberDAO = new MemberDAO();
        IssueDAO issueDAO = new IssueDAO();

        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Add Member");
            System.out.println("6. View All Members");
            System.out.println("7. Issue Book");
            System.out.println("8. Return Book");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Title: ");    String title = sc.nextLine();
                    System.out.print("Author: ");   String author = sc.nextLine();
                    System.out.print("Quantity: "); int qty = sc.nextInt();
                    bookDAO.addBook(title, author, qty);
                    break;
                case 2:
                    bookDAO.viewAllBooks();
                    break;
                case 3:
                    System.out.print("Enter keyword: "); String kw = sc.nextLine();
                    bookDAO.searchBook(kw);
                    break;
                case 4:
                    System.out.print("Enter Book ID to delete: "); int bid = sc.nextInt();
                    bookDAO.deleteBook(bid);
                    break;
                case 5:
                    System.out.print("Name: ");  String name = sc.nextLine();
                    System.out.print("Email: "); String email = sc.nextLine();
                    System.out.print("Phone: "); String phone = sc.nextLine();
                    memberDAO.addMember(name, email, phone);
                    break;
                case 6:
                    memberDAO.viewAllMembers();
                    break;
                case 7:
                    System.out.print("Book ID: ");   int bookId = sc.nextInt();
                    System.out.print("Member ID: "); int memId = sc.nextInt();
                    issueDAO.issueBook(bookId, memId);
                    break;
                case 8:
                    System.out.print("Issue ID: "); int issueId = sc.nextInt();
                    issueDAO.returnBook(issueId);
                    break;
                case 9:
                    System.out.println("Goodbye! 👋");
                    System.exit(0);
                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}