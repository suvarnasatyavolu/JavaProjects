package javaProgramsPractice;

import java.util.Scanner;

public class Exception_pgm {

	public static void main(String[] args) {
		try {
		int a=1/0;
		System.out.println(a);
		}catch(Exception e) {
			System.out.println("canot divide with zero");
		}
		try {
		Scanner s1=new Scanner(System.in);
		System.out.println("Please enter the size of an array:");
		int rollno[]=new int[s1.nextInt()];
		}
		catch(NegativeArraySizeException e) {
			System.out.println("Please enter only positvie number:");
			Scanner s1=new Scanner(System.in);
			int rollno[]=new int[s1.nextInt()];
			//System.out.println("size of array is "+Array.);
				
		}
		
		
	}

}
