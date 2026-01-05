package comparatorCode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Emp{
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
}

class SortBySal implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		Emp e1=(Emp)o1;
		Emp e2=(Emp) o2;
		if(e1.getSal()>e2.getId())
		{
			return 1;
		}
		else if(e1.getSal()<e2.getSal())
		{
			return 0;
		}
		else {
		return 0;
		}
	}
}

class SortByName implements Comparator{
	@Override
	public int compare(Object o1, Object o2) {
		Emp e1=(Emp)o1;
		Emp e2=(Emp) o2;
		if(e1.getName().equals(e2.getName()))
		{
			return 1;
		}
		else if(e1.getName().equals(e2.getName()))
		{
			return 0;
		}
		else {
		return 0;
		}
	}
}

public class ComparatorCodeWithOutUsingGeneric {
	public static void main(String x[])
	{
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
				
				SortBySal ss=new SortBySal();
				Collections.sort(al,ss);
				
				System.out.println("Emp sort by Sal by using comparator");

				for(Object obj:al)
				{
					Emp ee=(Emp)obj;
					System.out.println(ee.getId()+"\t"+ee.getName()+"\t"+ee.getSal());
				}
				
				SortByName sn=new SortByName();
				Collections.sort(al,sn);
				System.out.println("Emp sort by Name by using Comparator");

				for(Object obj:al)
				{
					Emp ee=(Emp)obj;
					System.out.println(ee.getId()+"\t"+ee.getName()+"\t"+ee.getSal());
				}
	}

}
