package javaProgramsPractice;

public class Testcase1 extends LaunchingAndQuitingParent{
	Testcase1(int a) {
		super(a);
		}
		void login() {
			super.login();//super keyword used to call parent class method of methodoverloading
			System.out.println("Login to application.");
		}
		//method overloading
		static void add(int a,int b) {
		int sum= a+b;
		System.out.println("Sum of a+b="+sum);
		}
		void subb(int a,int b) {
			int sub= a-b;
			System.out.println("a-b="+sub);
			}
	public static void main(String[] args) {
		Testcase1 tc=new Testcase1(5);
		lanchingbrowser();
		closebrowser();
		takescreenshot_pass();
		
		add(4,5,9);
		tc.subb(88,44);
		
		tc.login();
		//access modifer
		
		Amazonweb amazonweb = new Amazonweb();
		amazonweb.searchproduct();
	}

}
