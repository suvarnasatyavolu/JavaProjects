package javaProgramsPractice;

public class LaunchingAndQuitingParent extends Screenshort_Grandparent{
	LaunchingAndQuitingParent(int a){
		System.out.println("Parent class constructor");
	}
		static void lanchingbrowser()
		{
			System.out.println("Grand parent browser");
		}
		static void closebrowser()
		{
			System.out.println("Grand parent browser close");
		}
		//method overloading
		static void add(int a,int b,int c) {
			int sum= a+b+c;
			System.out.println("Sum of a+b+c="+sum);
			}
		void subb0(int a,int b,int c) {
			int sub= a-b-c;
			System.out.println("a-b-c="+sub);
			}
		//using super keyword
		void login() {
			System.out.println("Login to application from parent class");
			
		}
}
