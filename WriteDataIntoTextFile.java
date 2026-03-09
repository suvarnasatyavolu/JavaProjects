package javaProgramsPractice;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WriteDataIntoTextFile {
	public static void main(String args[]) throws IOException
	{
		FileWriter fw=new FileWriter("C:\\Automation Testing\\Test123.txt");
		BufferedWriter bw=new BufferedWriter(fw);
		bw.write("Selinum java");
		bw.write("Write data into text file program");
		System.out.println("Finished");
		bw.close();
	}
}
