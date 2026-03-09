package javaProgramsPractice;

public class Amazonweb extends Amazonlogin{
	void searchproduct() {
		System.out.println("search product");

	}

	public static void main(String[] args) {
		Amazonweb ab=new Amazonweb();
		ab.registration();
		ab.login();
		ab.searchproduct();
		ab.logout();
		ab.fail();
	}

	@Override
	void login() {
		System.out.println("login");

	}

	@Override
	void logout() {
		System.out.println("logout");

	}

	@Override
	void registration() {
		System.out.println("registration");

	}

	@Override
	public void loginwithotp() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void loginwithoutotp() {
		// TODO Auto-generated method stub
		
	}

}
