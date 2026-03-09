package javaProgramsPractice;

public class CountvowelsString {

	public static void main(String[] args) {
		  System.out.println("Find vowels in String pgm");
	        String s1="Welcome";
	        char[] s2={'a','e','i','o','u','A','E','I','O','U'};
	        int count=0;
	        for(int i=0;i<s1.length();i++) {
	        	 char currentchar=s1.charAt(i);
	  	       
	        	for(char vowel:s2) {
	        	if( 	currentchar == vowel
	 	       ) {
	        	count++;
	        	break;
	        }
	        }
	}
	System.out.println("Count is:"+count);
	System.out.println("Count is:"+"Welcome".replaceAll("[^aeiouAEIOU]","").length());
	
	}
	}
	
	
	

