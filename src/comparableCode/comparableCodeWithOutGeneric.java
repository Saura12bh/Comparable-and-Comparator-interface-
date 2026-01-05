package comparableCode;
import java.util.*;
class Emp implements Comparable
{
	//pojo class 
	private int id;
	private String name;
	private int sal;
	public void setId(int id)
	{
		this.id=id;
	}
	public int getId()
	{
		return id;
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
	
	//comprable overide method
	public int compareTo(Object o) {
		Emp e=(Emp)o;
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

public class comparableCodeWithOutGeneric {

	public static void main(String[] args) {
		
		//arrayList 
		ArrayList al=new ArrayList();
		Emp e=new Emp();
		e.setId(1);
		e.setName("a");
		e.setSal(100);
		Emp e1=new Emp();
		e1.setId(2);
		e1.setName("b");
		e1.setSal(10);
		Emp e2=new Emp();
		e2.setId(3);
		e2.setName("c");
		e2.setSal(1000);
		Emp e3=new Emp();
		e3.setId(4);
		e3.setName("d");
		e3.setSal(1);
		
		//add data in ArrayList
		al.add(e);
		al.add(e1);
		al.add(e2);
		al.add(e3);

		//display data without sorting
		for(Object obj:al)
		{
			Emp ee=(Emp)obj;
			System.out.println(ee.getId()+"\t"+ee.getName()+"\t"+ee.getSal());
		}

	
	Collections.sort(al);
	System.out.println("After sort emp using comparable based on salary");
	//display data with sorting
	for(Object obj:al)
	{
		Emp ee=(Emp)obj;
		System.out.println(ee.getId()+"\t"+ee.getName()+"\t"+ee.getSal());
	}
	}

}
