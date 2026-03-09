package javaProgramsPractice;

public class ReverseString {

	public static void main(String[] args) {
		System.out.println("Reverse String");
		String input="MOM";
		String output="";
		for(int i=input.length()-1;i>=0;i--)
		{
			char c=input.charAt(i);
			output=output+c;
		}
		System.out.println(output);
		boolean b1=input.equals(output);
		if(b1==true) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not a Palindrome");
		}
	
	 String a="Suvarna sai";
     String output2="";
        for(int i=a.length()-1;i>=0;i--){
            char c1=a.charAt(i);
            output2=output2+c1;
            
        }System.out.println(output2);
        if(a.equals(output2)) {
        	System.out.println("Both are equal.");
        }else {
        	System.out.println("Both are not equal.");
       }
        System.out.println(a.replaceAll("[A-Z]", " "));
        System.out.println(a.toLowerCase());
          
        	
	}
	
}
