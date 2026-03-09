package javaProgramsPractice;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetProperty {

	public static void main(String[] args) {
		Set s1=new HashSet();
		s1.add("sita");
		s1.add("45");
		s1.add("Ram");
		s1.add(89);
		s1.add(89);
		s1.add(null);
		s1.add(null);
		
		System.out.println(s1);
		Set<Character> s2=     new HashSet<Character>();
		s2.add('a');
		s2.add('c');
		s2.add('h');
		System.out.println(s2);
		s2.remove('c');
		System.out.println(s2);
		/*s2.addAll();
		s2.clear();
		s2.contains();
		s2.containsAll();
		s2.hashCode();
		s2.isEmpty();
		*/
		
		Iterator<Character> s3=s2.iterator();
		//System.out.println(s3);
		while(s3.hasNext()) {
			System.out.println(s3.next());
		}
		
	}

}
