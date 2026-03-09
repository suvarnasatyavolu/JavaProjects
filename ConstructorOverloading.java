package javaProgramsPractice;

public class ConstructorOverloading {
		    ConstructorOverloading(){
	        this(4,4);
	        System.out.println("Default");
	        
	    }
	    ConstructorOverloading(char a, char b){
	        System.out.println("Const 1");
	    }
	        ConstructorOverloading(int a, int b){
	            this(4.44);
	        System.out.println("Const 2");
	    }
	    ConstructorOverloading(double a){
	        System.out.println("Const 3");
	    }


	    public static void main(String[] args) {
	        System.out.println("Constructor over loading");
	        ConstructorOverloading cl = new ConstructorOverloading();
	        
	    
	}
}
