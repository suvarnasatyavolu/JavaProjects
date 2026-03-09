package javaProgramsPractice;
import java.util.Enumeration;
import java.util.Vector;
public class Vecctorpgm {

	public static void main(String[] args) {
		Vector v1=new Vector();
		//vector is a legacy class
		v1.addElement(90);
		v1.addElement(100);
		v1.addElement(20);
		v1.addElement(30);
		v1.addElement(null);
		v1.addElement(null);
		
		System.out.println(v1);
		System.out.println(v1.firstElement()); 
		System.out.println("capacity:"+v1.capacity());
		Enumeration e1=v1.elements();
		while(e1.hasMoreElements()) {
			System.out.println(e1.nextElement());
			
		}
	}

}
