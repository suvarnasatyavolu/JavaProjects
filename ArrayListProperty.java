package javaProgramsPractice;
import java.util.ArrayList;
public class ArrayListProperty {

	public static void main(String[] args) {
		ArrayList<Integer> a1=new ArrayList<Integer>();
		a1.add(90);
		a1.add(45);
		a1.add(55);
		/*a1.add(3.2);
		a1.add("sai");
		a1.add(false);
		a1.add("My name is sai");
		*/
		System.out.println(a1);
		ArrayList<String> a2=new ArrayList<String>();
		a2.add("Ram");
		a2.add("sai");
		a2.add("Riya");
		a2.add("1234");
		a2.add("sai");
		a2.add("Riya");
		a2.add("1234");
		a2.add(null);
		System.out.println(a2);
		
		ArrayList<String> a3=new ArrayList<String>();
		a3.addAll(a2);
		a2.clear();
		System.out.println(a3);
		System.out.println(a2);
		
		boolean b1=a2.isEmpty();
		System.out.println(b1);
		
		System.out.println(a3.contains("Ram"));
	}

}
