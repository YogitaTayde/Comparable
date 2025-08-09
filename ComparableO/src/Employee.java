import java.util.Set;
import java.util.TreeSet;

public class Employee {
	public static void main(String[] args) {
		Employees e1 = new Employees(1, "yogita");
		Employees e2 = new Employees(11, "prerna");
		Employees e3 = new Employees(45, "tayde");
		Set s = new TreeSet();
		s.add(e1);
		s.add(e2);
		s.add(e3);
		System.out.println(s);
	}
}

class Employees implements Comparable<Employees> {
	private int id;
	private String name;

	@Override
	public int compareTo(Employees e) {
		// TODO Auto-generated method stub
		if (this.id < e.getId())
		return -1;
		if (this.id > e.getId())
			
		return 1;

		return 0;
	}


	@Override
	public String toString() {
		return "Employees [id=" + id + ", name=" + name + "]";
	}

	public Employees(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
