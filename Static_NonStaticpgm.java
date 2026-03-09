package javaProgramsPractice;

public class Static_NonStaticpgm {
	static void add(int a,int b) {
		System.out.println("Static method:Sum is:"+(a+b));
	}
	void sub(int a,int b) {
		System.out.println("NonStatic method:Sub is:"+(a-b));
	}
	Static_NonStaticpgm(){
		System.out.println("Constructor");
	}
	public static void main(String args[]) {
		System.out.println("Main method");
		add(45,55);
		Static_NonStaticpgm o1=new Static_NonStaticpgm();
		o1.sub(85,45);
	}
	
}
