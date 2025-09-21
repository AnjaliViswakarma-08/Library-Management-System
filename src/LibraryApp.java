package src;
import java.util.*;
import src.model.*;
import src.service.*;

class LibraryApp {
    private static Scanner sc=new Scanner(System.in);
    private static BookService bs = new BookService();
    public static void main(String[] args) {
        int choice;
        do{
             System.out.println("\n==== Library Menu ====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice=sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1->addBook();
                case 2->viewBook();
                case 3->updateBook();
                case 4->deleteBook();
                case 5->System.out.println("Goodbye!!");
                default->System.out.println("Invalid choice!");
            }

        }while(choice!=5);
    }
    
    public static void addBook()
    {
        System.out.println("Enter the Book ID : ");
        int id = sc.nextInt();sc.nextLine();
        System.out.println("Enter Title :");
        String ti = sc.nextLine();
        System.out.println("Enter Author :");
        String au = sc.nextLine();

        Book b = new Book(id,ti,au,"Available");
        bs.addBook(b);
        System.out.println("✅ Book added");
    }
    public static void viewBook()
    {
        List<Book> lib=bs.getAllBooks();
        if(lib.isEmpty()) {
            System.out.println("No Books Found");
        }
        else {
            System.out.println("\nID | Title | Author | Status");
            for(Book i:lib)
                System.out.println(i.toString()); 
        }
    }
    public static void updateBook()
    {
        System.out.println("Enter the Book Id to Update : ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter new Title :");
        String nt = sc.nextLine();
        System.out.println("Enter new Author :");
        String na = sc.nextLine();

        boolean up = bs.updateBook(id,nt,na);
        if(up)
            System.out.println("✅ Book updated!");
        else 
            System.out.println("❌ Book not found.");

    }
    public static void deleteBook()
    {
        System.out.println("Enter the Book ID to delete : ");
        int id=sc.nextInt();
        sc.nextLine();
        boolean dl=bs.deleteBook(id);
        if(dl) 
            System.out.println("✅ Book deleted!");
        else 
            System.out.println("❌ Book not found.");
    
    }
}