package library;

import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        LibraryService service = new LibraryService();
        User user = null;

        while (user == null) {
            System.out.println("1 Register\n2 Login");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Username: ");
                String u = sc.nextLine();
                System.out.print("Password: ");
                String p = sc.nextLine();
                service.register(u, p);
            } else {
                System.out.print("Username: ");
                String u = sc.nextLine();
                System.out.print("Password: ");
                String p = sc.nextLine();
                user = service.login(u, p);
            }
        }

        while (true) {
            System.out.println("1 Add Book\n2 View Books\n3 Recommend\n4 Exit");
            int c = sc.nextInt();
            sc.nextLine();

            if (c == 1) {
                service.addBook(sc.nextLine(), sc.nextLine(), sc.nextLine());
            }
            if (c == 2) {
                for (Book b : service.viewBooks())
                    System.out.println(b.title + " " + b.author);
            }
            if (c == 3) {
                for (Book b : service.recommendBooks(sc.nextLine()))
                    System.out.println(b.title);
            }
            if (c == 4) break;
        }
        sc.close();
    }
}
