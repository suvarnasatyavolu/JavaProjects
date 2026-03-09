package javaProgramsPractice;

import java.util.Scanner;

public class SwichCase_pgm {

	public static void main(String[] args) {
		Scanner s1=new Scanner(System.in);
		System.out.println("Enter input from 1 to 4:");
		int s=s1.nextInt();
		switch(s){
		case 1: System.out.println("Launch chrome");
				break;
		case 2: System.out.println("Launch safari");
				break;
		case 3: System.out.println("Launch mozilla");
				break;
		case 4: System.out.println("Launch Edge");
				break;
		default:System.out.println("Worng input select from 1 to 4");
		
		}
	}

}
