package javaProgramsPractice;

import java.util.ArrayList;
import java.util.Collection;

class CollectionProperty {

	public static void main(String[] args) {
		Collection<Double> s1=new ArrayList<Double>();
		s1.add(7.889978788);
		s1.addAll(s1);
		s1.clear();
		s1.contains(s1);
		s1.containsAll(s1);
		s1.equals(s1);
		s1.isEmpty();
		s1.remove(s1);
		
	
	}

	
}
