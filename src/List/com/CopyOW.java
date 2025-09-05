package List.com;
import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public class CopyOW {

	public static void main(String[] args) {
List<String> l= new ArrayList<>();
l.add("item 1");
l.add("item 2");
l.add("item3");
Thread read=new Thread(()->{
	try {
		while(true) {
			for(String i:l) {
				System.out.println("reading item"+i);
				Thread.sleep(100);
			}
		}
	}
	catch(Exception e) {
		System.out.println("exception in reader thread"+e);
	}
});
Thread write=new Thread(()->{
	try {
		Thread.sleep(500);
		l.add("item 4;");
		System.out.println("added 4tth item");
		Thread.sleep(500);
		l.remove("item1");
		System.out.println("removed item1 in list");
	}
	catch(Exception e) {
		e.printStackTrace();
	}
	
});
read.start();
write.start();

	}

}
