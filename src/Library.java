import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class Library {
    private final ArrayList<Book> books = new ArrayList<>();
    private final Scanner sc = new Scanner(System.in);
    File file = new File("Books.txt");

    public void addBook(){
        System.out.print("Book ID : ");
        int ID = sc.nextInt();
        sc.nextLine();

        //check for duplicate IDs
        if(findBookID(ID) != null){
            System.out.println("Book ID already exists!");
            return; // exit the method without adding
        }

        System.out.print("Title of the book : ");
        String title = sc.nextLine();

        System.out.print("Author's name : ");
        String name = sc.nextLine();

        Book book = new Book(ID,title,name);
        books.add(book);
        System.out.println("Book Added Successfully.");
        System.out.println(books);

    }
    public void viewBooks(){
        for(Book b:books){
            System.out.println(b);
            //System.out.println();
        }

    }
    public void borrowBook(Book book,String borrower,String date){
        if(book.isAvailable()){
            book.setAvailable(false);
            book.setBorrowerName(borrower);
            book.setDueDate(date);
            System.out.println("Book borrowed successfully.");
        }
        else{
            System.out.println("Book is already borrowed");
        }
    }
    public void returnBook(Book book){
        if(!book.isAvailable()){
            book.setAvailable(true);
            book.setBorrowerName(null);
            book.setDueDate(null);
            System.out.println("Book returned successfully.");
        }
        else{
            System.out.println("Book is not borrowed");
        }
    }
    public void saveToFile() throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(file));

        for(Book b: books){
            writer.write(b.getBookID() + "," +
                    b.getTitle() + "," +
                    b.getAuthor() + "," +
                    b.isAvailable() + "," +(b.getBorrowerName()==null ? "null" : b.getBorrowerName())+","+( b.getDueDate()==null ? "null" : b.getDueDate()
                    ));
            writer.newLine();
        }
        writer.close();
        System.out.println("Books save to file successfully");

    }
    public void readFromFile() throws IOException {
        if(!file.exists()){
            System.out.println("No file found");
            return;
        }
        BufferedReader reader = new BufferedReader(new FileReader(file));

        String line;
        while((line= reader.readLine())!=null){
            String[] parts = line.split(",");
            if (parts.length < 6) {
                System.out.println("Skipping invalid line: " + line);
                continue;
            }

            int id = Integer.parseInt(parts[0]);
            String title = parts[1];
            String author = parts[2];
            boolean available = Boolean.parseBoolean(parts[3]);
            String borrower = parts[4].equals("null")?null : parts[4];
            String dueDate = parts[5].equals("null")?null : parts[5];

            Book book = new Book(id,title,author);
            book.setAvailable(available);
            book.setBorrowerName(borrower);
            book.setDueDate(dueDate);

            books.add(book);
        }
        reader.close();
        System.out.println("Books read from file successfully");
    }
    public Book findBookID(int id){
        for(Book b:books){
            if(b.getBookID()==id){
                return b;
            }
        }
        return null;
    }
    private void printMenu() {
        System.out.println("1. Add Book");
        System.out.println("2. View Book");
        System.out.println("3. Borrow Book");
        System.out.println("4. Return Book");
        System.out.println("5. Save To File");
        System.out.println("6. Read From File");
        System.out.println("7. Exit");

        System.out.print("Choose an option : ");
    }
    public void run() throws IOException {
        System.out.println("Library Management System");

        while (true) {
            printMenu();
            int optionNumber = sc.nextInt();
            sc.nextLine();

            switch (optionNumber) {
                case 1 -> addBook();
                case 2 -> viewBooks();
                case 3 -> {

                    System.out.print("Enter thr book ID : ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter the borrower name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter the due date : ");
                    String date = sc.nextLine();

                    Book book = findBookID(id);
                    if (book != null) {
                        borrowBook(book, name, date);
//                        System.out.println("Book borrowed successfully.");
                    } else {
                        System.out.println("No book with that ID.");
                    }
                }
                case 4 -> {
                    System.out.print("Enter the book ID : ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    Book book = findBookID(id);
                        if (book != null) {
                            returnBook(book);
//                            System.out.println("Book returned successfully.");
                        } else {
                            System.out.println("No book with that ID");
                        }
                    }
                case 5 -> saveToFile();
                case 6 -> readFromFile();
                case 7 -> {
                    System.out.println("Thank you...Exiting");
                    System.exit(0);
                    }
                default -> System.out.println("Please enter a correct option number.");
            }

        }
    }
}

