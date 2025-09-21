package src.service;

import src.model.Book;
import src.util.FileUtil;
import java.util.*;

public class BookService {
    private final String FN = "data/books.txt";
    
    //Create :  Add a new Book
    public void addBook(Book b) {
        FileUtil.appendLine(FN, b.toString()); 
        System.out.println("✅ "+ b.getTitle() +" added ");
    }
    // Read : Get all books data
    public List<Book> getAllBooks() {
        List<String> lines=FileUtil.readFile(FN);
        List<Book> lib=new ArrayList<>();
        for(String s:lines) {
            Book x=Book.fromString(s);
            if(x!=null) {
                lib.add(x);
            }
        }
        return lib;
    }
    //update : updates the book data
    public boolean updateBook(int id, String title, String author) {
        List<Book> lib = getAllBooks();
        boolean updated = false;

        for(Book i:lib) {
            if(i.getId()==id) {
                i.setTitle(title);
                i.setAuthor(author);
                updated=true;
                break;
            }
        }

        // update the data in DB i.e Books.txt 
        // Write back the entire list in the DB

        // we converted the lib of book type to data of String type
        List<String> data=new ArrayList<>();
        for(Book i:lib) {
            data.add(i.toString());
        }

        // call the writerfile func in fileutil and pass filename and data as arguements
        FileUtil.writeFile(FN, data);
        
        return updated;
    }

    // Delete book by ID
    public boolean deleteBook(int id) {
        List<Book> lib=getAllBooks();
        
        // boolean del = lib.removeIf(b -> b.getId()==id); // lamba funtion

        boolean del=false;
        for(int i=0; i<lib.size(); i++)
            if(lib.get(i).getId()==id) {
                lib.remove(i);
                del=true;
                break;
            }

        // Updating the Db
        List<String> data=new ArrayList<>();
        for(Book i:lib)
            data.add(i.toString());
        FileUtil.writeFile(FN, data);

        return del;
    }
    
}
