package comparableCode;

import java.util.ArrayList;
import java.util.Collections;

class Emp1 implements Comparable<Emp1> {
	private int id;
	private String name;
	private int sal;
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
	public int getSal() {
		return sal;
	}
	public void setSal(int sal) {
		this.sal = sal;
	}
	//jr aplya yethe emp1 cha object use kraycha asel tr vrti interface la Class ch nav deych
	public int compareTo(Emp1 e) {
		if(this.sal >e.sal)
		{
			return 1;
		}
		 else if(this.sal<e.sal)
		{
			return -1;
		}
		 else {
		return 0;
		 }
	}

}

public class comparableCodeWithGeneric {
	public static void main(String[] args) {

		//arrayList 
		ArrayList<Emp1> al=new ArrayList<>();
		Emp1 e=new Emp1();
		e.setId(1);
		e.setName("a");
		e.setSal(100);
		Emp1 e1=new Emp1();
		e1.setId(2);
		e1.setName("b");
		e1.setSal(10);
		Emp1 e2=new Emp1();
		e2.setId(3);
		e2.setName("c");
		e2.setSal(1000);
		Emp1 e3=new Emp1();
		e3.setId(4);
		e3.setName("d");
		e3.setSal(1);
		
		//add data in ArrayList
		al.add(e);
		al.add(e1);
		al.add(e2);
		al.add(e3);

		//display data without sorting
		for(Emp1 ee:al)
		{
			System.out.println(ee.getId()+"\t"+ee.getName()+"\t"+ee.getSal());
		}

	
	Collections.sort(al);
	System.out.println("After sort emp using comparable based on salary");
	//display data with sorting
	for(Emp1 ee:al)
	{
		System.out.println(ee.getId()+"\t"+ee.getName()+"\t"+ee.getSal());
	}
		
	}
}
