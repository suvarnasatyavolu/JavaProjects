package javaProgramsPractice;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ReadDataFromTextFile {
		public static void main(String args[]) throws IOException {
		//Approch1
		/*	FileReader fr=new FileReader("C:\\Automation Testing\\test.txt");
			BufferedReader br=new BufferedReader(fr);
			String str;
			//dont know size go for while loop
			while((str = br.readLine())!=null) {
				System.out.println(str);
				
			}
			br.close();
		
		//Approch2:Using Scanner &File
			File file=new File("C:\\\\Automation Testing\\\\test.txt");
			Scanner sc=new Scanner(file);
			//loop for content
			while(sc.hasNextLine()) {
				System.out.println(sc.nextLine());
			}
		*/
			//Approch3
			File file=new File("C:\\\\Automation Testing\\\\test.txt");
			Scanner sc=new Scanner(file);
			sc.useDelimiter("\\Z");
			System.out.println(sc.next());
		}
	}
