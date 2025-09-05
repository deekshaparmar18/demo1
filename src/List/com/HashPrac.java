package List.com;
import java.util.*;

public class HashPrac {

	public static void main(String[] args) {
		HashMap<Integer,String> h=new HashMap<>();
		h.put(1, "deeksha");
		h.put(2, "john");
		h.put(3,"leo");
		System.out.println(h);
		String s= h.get(3);
		System.out.println(s);
	
	}

}
