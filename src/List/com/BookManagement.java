package List.com;

import java.io.*;
import java.util.*;

class Books implements Serializable {
	private static final long serialVersionUid = 1l;
	private int id;
	private String title;
	private String author;
	private double price;

	public Books(int id, String title, String author, double price) {
		super();
		this.id = id;
		this.title = title;
		this.author = author;
		this.price = price;
	}

	public int getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String toString() {
		return "bookid" + id + "," + "title" + title + "," + "author" + author + "price is " + price;
	}

}

public class BookManagement {
	private static Map<Integer, Books> m = new HashMap<>();
	static Scanner sc = new Scanner(System.in);
	private static final String BINARY_FILE = "book.dat";
	private static final String TEXT_FILE = "book.txt";

	public static void main(String[] args) {
		int choice;
		do {
			System.out.println("----Books Management System----");
			System.out.println("1. Add books");
			System.out.println("2. View Books");
			System.out.println("3.search book by id");
			System.out.println("4. remove book");
			System.out.println("5. sort book by title");
			System.out.println("6.update book details");
			System.out.println("7. save books to binary file");
			System.out.println("8.loadbooks from binary file");
			System.out.println("9.save books to text file");
		     System.out.println("10. load books from text file");
			System.out.println("11. exit");
			System.out.println("enter you choice");
			choice = sc.nextInt();
			switch (choice) {
			case 1:
				addBooks();
				break;
			case 2:
				viewBook();
				break;
			case 3:
				searchBooks();
				break;
			case 4:
				removeBook();
				break;
			case 5:
				sortBooks();
			case 6:
				updateBook();
				break;
			case 7:
				saveBooksToBinaryFile();
				break;
			case 8:
				loadBooksFromBinary();
				break;
			case 9:
				saveBooksToTextFile();
				break;
			case 10: loadBooksFromTextFile();
			case 11:
				System.out.println("===Existing===");
				break;
			default:
				System.out.println("**Wrong Choice**");

			}
		} while (choice != 11);
	}

	private static void addBooks() {
		System.out.println("enter books id");
		int id = sc.nextInt();
		sc.nextLine();
		if (m.containsKey(id)) {
			System.out.println("book already exists");
			return;
		}
		System.out.println("enter title");
		String title = sc.nextLine();
		System.out.println("enter author name");
		String author = sc.nextLine();
		System.out.println("enter price");
		double price = sc.nextDouble();
		Books b = new Books(id, title, author, price);
		m.put(id, b);
		System.out.println("books added successfully");
	}

	private static void viewBook() {
		if (m.isEmpty()) {
			System.out.println("no books available");
			return;
		}
for(Books b:m.values()) {
	System.out.println(b);
}
	}
	private static void searchBooks() {
		System.out.println("enter book id to search");
		int id=sc.nextInt();
		Books b=m.get(id);
		if(b!=null) {
			System.out.println(b);
		}
		else {
			System.out.println("book not found");
		}
	}
	private static void removeBook() {
		System.out.println("enter book id of which you want to remove");
		int id=sc.nextInt();
		if(m.remove(id)!=null) {
			System.out.println("books removed successfully");
		}
		else {
			System.out.println("book not found");
		}
		
	}
	private static void sortBooks() {
		if(m.isEmpty()) {
System.out.println("no books available to sort");
return ;
  }
	List<Books> bl=new ArrayList<>(m.values());
	bl.sort(Comparator.comparing(Books::getTitle));
	for(Books b:bl) {
		System.out.println(b);
	}
	)
	}
	private static void updateBook() {
		System.out.println("enter book id to update");
		int id=sc.nextInt();
		sc.nextLine();
		Books b=m.get(id);
		if(b==null) {
			System.out.println("book not found");
			return;
		}
		System.out.println("enter new title(leave blank for no change)");
		String title=sc.nextLine();
		if(!title.isEmpty()) {
			b.setTitle(title);
		}
		System.out.println("enter new author(leave blank for no change)");
		String author=sc.nextLine();
		if(!author.isEmpty()) {
			b.setAuthor(author);
		}
		System.out.println("enter new price(leave 0 for no change)");
		double price=sc.nextDouble();
		if(price>0) {
			b.setPrice(price);
		}
System.out.println("book updated successfully");
		
	}
	private static void  saveBooksToBinaryFile() {
		try(ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream(BINARY_FILE))){
			oos.writeObject(m);
System.out.println("save books to binary file");

		}
		catch(IOException e) {
			System.out.println("error saving books"+e.getMessage());
		}
	}
	@SuppressWarnings("unchecked")
	private static void loadBooksFromBinary() {
		File file=new File(BINARY_FILE);
		if(!file.exists()) {
			return;
		}
		try(ObjectInputStream ois=new ObjectInputStream(new FileInputStream(file))) {
			m=(Map<Integer,Books>)ois.readObject();
			System.out.println("book loaded from binary file");
			
		}
		catch(IOException | ClassNotFoundException e) {
			System.out.println("error"+e.getMessage());
		}
	}
	private static void saveBooksToTextFile() {
		try(PrintWriter pw=new PrintWriter(new FileWriter(TEXT_FILE))){
			for(Books b:m.values()) {
				pw.println(b.getId()+" "+b.getAuthor()+" "+b.getPrice()+" "+b.getTitle());
			}
			System.out.println("saved");
		}
		catch(IOException e) {
			System.out.println("error"+e.getMessage());
		}
		
	}
	private static void loadBooksFromTextFile() {
		try(Scanner sc=new Scanner(new File(TEXT_FILE))){
			while(sc.hasNextLine()) {
				String l=sc.nextLine();
				System.out.println(l);
			}
		}
		catch(IOException e) {
			System.out.println("error"+e.getMessage());
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
