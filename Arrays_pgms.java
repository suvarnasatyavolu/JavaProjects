package javaProgramsPractice;

import java.util.Arrays;
import java.util.Scanner;

public class Arrays_pgms {

	public static void main(String[] args) {
		Scanner s1=new Scanner(System.in);
		System.out.println("Arrays programs");
		/*System.out.println("Enter size of array:");
		int size=s1.nextInt();
		String[] name=new String[size];
		int[] age=new int[5];
		
		for(int i=0;i<name.length;i++) {
			System.out.println("Enter name:");				
			name[i]=s1.next();
			System.out.println("Enter age:");
			age[i]=s1.nextInt();
			
		}
		
		name[0]="sai";
		name[1]="Bhuvana";
		name[2]="Hishnu";
		name[3]="Himesh";
		name[4]="Balaji";
		age[0]=35;
		age[1]=28;
		age[2]=5;
		age[3]=5;
		age[4]=40;
		System.out.println("Arrays is "+Arrays.toString(name));
				System.out.println("Arrays is "+Arrays.toString(age));
		System.out.println("Name:"+Arrays.toString(name)+"Age:"+Arrays.toString(age));
		
		for(int i=0;i<name.length;i++) {
			System.out.println("Name:"+name[i]+" Age:"+age[i]);
		}*/
		String[] a=new String[5];
		a[0]="sai";
		a[1]="Bhuvana";
		a[2]="Hishnu";
		a[3]="Himesh";
		a[4]="Balaji";
		
		String[] a1=new String[a.length];
		for(int i=0;i<a1.length;i++) {
			a1[i]=a[i];
		}
		System.out.println("Arrays is "+Arrays.toString(a1));
		
		String[] a2=new String[a.length];
		for(int i=0;i<a.length;i++
				
				) {
				
			a2[i]=a[a.length-1-i];
		}
		System.out.println("Arrays is "+Arrays.toString(a2));
		
		
	}
}
