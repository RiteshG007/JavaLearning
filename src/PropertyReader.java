import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Properties;


public class PropertyReader {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		
		/*Properties prop=new Properties();
		FileInputStream fis=new FileInputStream("D:/Selenium/Code/Java/config.properties");
		prop.load(fis);		
		System.out.println(prop.getProperty("url"));*/
		
		
		/*File f=new File("D:/Selenium/Code/Java/test.txt");
		
		FileWriter fw=new FileWriter("D:/Selenium/Code/Java/test.txt");
		BufferedWriter bfw=new BufferedWriter(fw);
		bfw.write("Automation QA Hub");
		bfw.newLine();
		bfw.append("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
		bfw.flush();
		*/
		
		FileReader fw=new FileReader("D:/Selenium/Code/Java/test.txt");
		BufferedReader bfw=new BufferedReader(fw);
		System.out.println(bfw.readLine());
		System.out.println(bfw.read());
		System.out.println(bfw.lines());
		
	

	}

}
