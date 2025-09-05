package List.com;
import java.util.Map;
import java.util.HashMap;
import java.util.Objects;
class Person{
	private String name;
	private int id;
	public Person(String name, int id) {
		this.name = name;
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public int getId() {
		return id;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Person other = (Person) obj;
		return id == other.id && Objects.equals(name, other.name);
	}
	@Override
	public String toString() {
		return "Person [name=" + name + ", id=" + id + "]";
	}
	
	
	
}
public class HashCodeAndEqual {

	public static void main(String[] args) {
		HashMap<Person,String> m=new HashMap<>();
		Person p1=new Person("alice",1);
		Person p2=new Person("bob",2);
		Person p3=new Person("alice",1);
		m.put(p1,"engineer");
		m.put(p2, "designer");
		m.put(p3, "manager");
		System.out.println(m);

	}

}
