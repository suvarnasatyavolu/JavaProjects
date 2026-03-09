package javaProgramsPractice;

public class Ifblock_pgm {
	public static void main(String args[]) {
		int a=10,b=20,c=30;
		if(a<b) {
			System.out.println("b is grater than a");
			if(b<c) {
				System.out.println("c is grater than b");
			}
		}if(a>c) {
			System.out.println("a is grater than c");
		}
		
	}
}
