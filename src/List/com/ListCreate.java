package List.com;
import java.util.*;
public class ListCreate {

	public static void main(String[] args) {
	List<String> l=Arrays.asList("monday","tuesday");
	System.out.println(l);
	List <Integer> l1=List.of(1,2,3,4);
	l.set(1,"wednesday");
	System.out.println(l1);
	System.out.println(l.getClass().getName());
	}

}
