package List.com;
import java.util.*;
public class LinkedL {

	public static void main(String[] args) {
		LinkedList<Integer> l=new LinkedList<>();
		l.add(1);
		l.add(2);
		l.add(3);
		System.out.println(l.get(2));
		l.addLast(4);
		System.out.println(l);
		LinkedList<String> l1=new LinkedList<>(Arrays.asList("cat","dog","lion"));
LinkedList<String> l2=new LinkedList<>(Arrays.asList("cat","dog"));
l1.removeAll(l2);
System.out.println(l1);
	}

}
