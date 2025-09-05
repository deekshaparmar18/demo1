package List.com;
import java.util.*;
class Student4 implements Comparable<Student4>{
	String name;
	int rollno;
	int marks;
	Student4(String name,int rollno,int marks){
		this.name=name;
		this.rollno=rollno;
		this.marks=marks;
	}
	@Override
	public int compareTo(Student4 o) {
	
		return Integer.compare(this.marks, o.marks); 
	}
	@Override
	public String toString() {
		return "Student4 [name=" + name + ", rollno=" + rollno + ", marks=" + marks + "]";
	}
	
	
}
public class ProjHasMap {
private static HashMap<Integer,Student4> s=new HashMap<>();
static Scanner sc=new Scanner(System.in);

	public static void main(String[] args) {
		int choice;
		do {
		System.out.println("--**Student Report Card**---");
	System.out.println("1.Add Student");
	System.out.println("2.Display Students in insertion order");
	System.out.println("3.display sort by roll no");
	System.out.println("4.display student sort by marks using comparable");
	System.out.println("5.display Students sort by their name");
	System.out.println("6.search student by roll no");
	System.out.println("7.exit");
	System.out.println("enter choice");
	choice=sc.nextInt();
	switch(choice) {
	case 1:addStudent();break;
	case 2: InsertOrder();break;
	case 3: byRollNo();break;
	case 4:byMarks();break;
	case 5:searchStudent();break;
	default:System.out.println("exitingggggggg");
	}}while(choice!=6);}
	public static void addStudent() {
		System.out.println("enter name");
		String name=sc.next();
		System.out.println("enter rollno");
		int rollno=sc.nextInt();
		System.out.println("enter marks");
		int marks=sc.nextInt();
		s.put(rollno,new Student4(name,rollno,marks));
		System.out.println("Student added successfully");
	}
	public static void InsertOrder() {
		LinkedHashMap<Integer,Student4> lm=new LinkedHashMap<>(s);
		Set<Integer>key=lm.keySet();
		for(int i:key) {
			System.out.println(lm.get(i));
		}
		
	}
	public static void byRollNo() {
		SortedMap<Integer,Student4> sm=new TreeMap<>(s);
		Set<Map.Entry<Integer, Student4>> e=sm.entrySet();
		for(Map.Entry<Integer, Student4> i: e) {
			System.out.println(i.getKey()+" "+i.getValue());
			
		}
		
	
	}
	public static void byMarks() {
		List<Student4> l=new ArrayList<>(s.values());
		l.sort(null);
		for(  Student4 i:l) {
			System.out.println(i);
		}
	}
	public static void searchStudent() {
		System.out.println("enter roll no to search");
		int rollno=sc.nextInt();
		Student4 o=s.get(rollno);
		if(o!=null) {
			System.out.println("foundddddd"+o);
			
		}
		else {
			System.out.println("X not found");
		}
	}
	

	}


