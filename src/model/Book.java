package src.model;

public class Book {
    // Data members
    private int id;
    private String title;
    private String author;
    private String status;

    // Parameterised Constructor
    public Book(int id, String title, String author, String status) {
        this.id=id;
        this.title=title;
        this.author=author;
        this.status=status;
    }
    // getters and setters
    //id
    public int getId() 
    {
        return this.id;
    }
    public void setId(int id)
    {
        this.id=id;
    }
    //title
    public String getTitle()
    {
        return this.title;
    }
    public void setTitle(String title)
    {
        this.title=title;
    }
    //author
    public String getAuthor()
    {
        return this.author;
    }
    public void setAuthor(String author) 
    {
        this.author=author;
    }
    //status
    public String getStatus()
    {
        return this.status;
    }
    public void setStatus(String status)
    {
        this.status = status;
    }

    // will convert the toString Data to a diff format: (id|title|author|status)
    @Override
    public String toString()
    {
        return id+"|"+title+"|"+author+"|"+status;
    }
    public static Book fromString(String s)
    {
        String av[] = s.split("\\|");
        if(av.length == 4)
        {
            int id = Integer.parseInt(av[0]);
            String title = av[1];
            String author = av[2];
            String status = av[3];
            return new Book(id,title,author,status);
        }
        return null;
    }
}
