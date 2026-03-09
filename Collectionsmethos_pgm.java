package javaProgramsPractice;
import java.util.*;
public class Collectionsmethos_pgm {

	public static void main(String[] args) {
		Collection<Integer> number=new ArrayList<Integer>();
		number.add(10);
		number.add(20);
		number.add(30);
		number.add(40);
		number.add(20);
		
		System.out.println(number);
		System.out.println("Max:"+Collections.max(number));
		System.out.println("Min:"+Collections.min(number));
		System.out.println("Frequencey of 20:"+Collections.frequency(number,20));
		
		List<Integer> list=new ArrayList<Integer>(Arrays.asList(45,22,33,88,99,11));
		Collections.sort(list);
		System.out.println("Sorted collection is:"+list);
		Collections.reverse(list);
		System.out.println("Reverse of list is"+list);
		Collections.shuffle(list);
		System.out.println("Shuffle of list is"+list);
		
		List<Integer> list2=Arrays.asList(3,5,8,7);
		int index=Collections.binarySearch(list2, 5);
		System.out.println("index of 5 in list is"+index);
		
		Collections.rotate(list2, 3);
		System.out.println("After rotation is"+list2);
		
		Collections.rotate(list2, -2);
		System.out.println("After rotation is"+list2);
		
}
}