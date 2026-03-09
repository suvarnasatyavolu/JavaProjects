package javaProgramsPractice;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapProperties {
		public static void main(String args[]) {
			Map m1=new HashMap();
			m1.put(7478,"sai");
			m1.put(7489, "ram");
			m1.put(7479, "ramana");
			System.out.println(m1);
			Map<Integer,String> m2=new HashMap<Integer,String>();
			m2.put(7478,"amir");
			m2.put(7489, "dhamu");
			m2.put(7479, "lalit");
			m2.put(7480, "kumar");
			m2.put(7481, "sunil");
			m2.put(7482, "smita");
			
			System.out.println(m2);
			
			//m2.putAll(m1);
			//m2.clear();
			String value= m2.get(7478);
			System.out.println(value);
			System.out.println(m2);
			m2.remove(7479);
			m2.remove(7480,"kumar");
			System.out.println(m2);
			m2.replace(7482, "Rahul");
			m2.replace(7481, "sunil","s");
			System.out.println(m2);
			System.out.println(m2.containsKey(7482));
			m2.putIfAbsent(7483,"pooja");
			System.out.println(m2);
			
			//boolean b1=m1.equals(m2);
			//System.out.println(b1);
			Set<Integer> s1=m2.keySet();
			Collection<String> s2=m2.values();
			
			
			/*Set<Entry<Integer,String>> s3=m2.entrySet();
			System.out.println("Iterating the keys:");
			for(Integer i3:m2.keySet()) {
				System.out.println(i3);
			}System.out.println("Iterating the values:");
			
			for(String i3:m2.values()) {
				System.out.println(i3);
			}System.out.println("Iterating the keys,values:");
			
			for(Entry<Integer, String> i3:m2.entrySet()) {
				System.out.println(i3);
			}*/
			Set<Entry<Integer,String>> s3=m2.entrySet();
			Iterator<Entry<Integer,String >> s4=s3.iterator();
			
			while(s4.hasNext())
			System.out.println(s4.next());
			}
}
