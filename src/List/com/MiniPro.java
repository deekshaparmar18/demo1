package List.com;
import java.util.*;
class Book{
	int id;
	String title,author,category;
	Book(int id,String title,String author,String category){
		this.id=id;
		this.title=title;
		this.author=author;
		this.category=category;
		
	}
	public String toString(){
		return "["+id+"]"+title+" by"+author+"("+category+")";
	}
}
public class MiniPro {
	static ArrayList<Book> books=new ArrayList<>();
	static HashMap<String,Book> issuedbook=new HashMap<>();
	static HashSet<Integer> bookid=new HashSet<>();
	public static void addBook(int id,String title,String author,String category) {
		if(bookid.contains(id)) {
			System.out.println("❌ book already exists");
		}
		Book b=new Book(id,title,author,category);
		books.add(b);
		bookid.add(id);
		System.out.println(" ✅ books added"+b);
	}
	public static void 
	

	public static void main(String[] args) {
		
	}

}
