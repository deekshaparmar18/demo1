package List.com;
import java.util.*;
public class Student1 {
private String name;
private int gpa;
public Student1(String name,int gpa) {
	this.name=name;
	this.gpa=gpa;
}
public String getName() {
	return name;
}
public int getgpa() {
	return gpa;
}
	public static void main(String[] args) {
	List<Student1> st=new ArrayList<>();
	st.add(new Student1("deeksha",5));
	st.add(new Student1("bob",9));
	st.add(new Student1("charlie",7));
	st.add(new Student1("akshit",4));
	Comparator <Student1> Comparator=java.util.Comparator.comparing(Student1::getgpa);
	st.sort(Comparator);
	for(Student1 s:st) {
		System.out.println(s.getName()+" "+s.getgpa());
	}

	}

}
