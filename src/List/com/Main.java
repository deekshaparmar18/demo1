package List.com;

import java.util.*;
class Person{
	private String name;
	private int id;
	public Person(String name,int id) {
		this.name=name;
		this.id=id;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String toString() {
		return " id "+id+" name "+ name;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}
	//@Override
	/*public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Person other = (Person) obj;
		return id == other.id && Objects.equals(name, other.name);
	*/
	
}
public class Main{
    public static void main(String[]args){
        Map<Person,String>m=new HashMap<>();
        Person p1=new Person("alice",1);
        Person p2=new Person("deeksha",2);
        Person p3=new Person("alice",1);
        m.put(p1, "designer");
        m.put(p2, "manager");
        m.put(p1, "engineer");
        System.out.println(m);
       
        
    }
    
}