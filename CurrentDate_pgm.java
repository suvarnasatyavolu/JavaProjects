package javaProgramsPractice;

import java.util.Date;

public class CurrentDate_pgm {

	public static void main(String[] args) {
	Date d=new Date();
	System.out.println("Current date is:"+d);
	String format1=d.toString();
	String date=format1.substring(8,10);
	System.out.println(date);
	String month=format1.substring(4,7);
	System.out.println(month);
	String year=format1.substring(format1.length()-4);
	System.out.println(year);
	String time=format1.substring(11,19);
	System.out.println(time);
	
	System.out.println("Date:"+date+":"+month+":"+year+" "+time);
	System.out.println("Date:"+date.concat("/")+month.concat("/")+year+" "+"Time:"+time);
	
	}

}
