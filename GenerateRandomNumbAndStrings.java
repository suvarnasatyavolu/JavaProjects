package javaProgramsPractice;

import java.util.Random;

import org.apache.commons.lang3.RandomStringUtils;

public class GenerateRandomNumbAndStrings {
	public static void main(String args[]) {
		//Approch1-Random
	Random rand=new Random();
	int rand_int=rand.nextInt(10);
	System.out.println(rand_int);
	System.out.println(rand.nextDouble());
	//Approch2 -Math
	System.out.println(Math.random());
	//Approch3-apache common-lang API
	//http://commons.apache.org/
	String randNum=RandomStringUtils.randomNumeric(15);
	System.out.println(randNum);
	
	//Random String alphabhetics
	String ranStr=RandomStringUtils.randomAlphabetic(5);
	System.out.println(ranStr);
	
	}
}
