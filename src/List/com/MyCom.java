package List.com;
import java.util.*;

public class MyCom implements Comparator<String> {

	public static void main(String[] args) throws Exception{
		List<String> l=new ArrayList<>();
		l.add("deeksha");
		l.add("joy");
		l.add("aman");
		l.sort((a,b)->a.length()-b.length());
		System.out.println(l);
		
	}


	@Override
	public int  compare( String o1, String o2) {
		
		return o1.length()-o2.length();
	}


	}


