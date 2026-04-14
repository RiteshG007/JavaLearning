import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class ListExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		 
		//String[] arr=new String[4];
		
		//ArrayList lst=new ArrayList();
		/*System.setProperty("webdriver.chrome.driver", "D:/Selenium/SeleniumSoftwares/ChromeDriver/chromedriver.exe");
		WebDriver driver=new ChromeDriver(); 
		driver.get("http://localhost:100");		
		driver.manage().window().maximize();
		
		List<String> st=new ArrayList<String>();
		
		
		String expStr="Aqua,blue,nature,orange";
        String actStr="";
		
		Select sel=new Select(driver.findElement(By.name("login_theme")));
		List<WebElement> lstEmt=sel.getOptions();
		System.out.println(sel.isMultiple());
		System.out.println("List size="+lstEmt.size());
		for(WebElement w:lstEmt)
		{
			System.out.println(w.getText());
			actStr=actStr+w.getText()+",";
			st.add(w.getText());
		}
		
		System.out.println("==============="+actStr.replace("orange,", "orange"));
		
		
		Collections.sort(st);*/
		
		
		
		/*List<String> lst=new ArrayList<String>();		
		lst.add("Modi");
		lst.add("Modi");
		lst.add("Shah");
		lst.add("Goyal");
		lst.add("Singh");*/
		//lst.add(10);
		//Collections.sort(lst);
		
		//lst.remove(2);
		
		
		/*System.out.println(lst.get(4));
		
		for(int i=0;i<lst.size();i++)
		{
			System.out.println(lst.get(i));
		}*/
	
		/*for(String i:lst)
		{
			System.out.println(i);
		}*/
		

		//Homework sorting by list and array
		
		/*//int[] arr={10,5,20,100,50,2,70};
		List<Integer> lst=new ArrayList<Integer>();
		lst.add(10);
		lst.add(5);
		lst.add(20);
		lst.add(100);
		lst.add(50);
		lst.add(2); 
		lst.add(70);
		//Collections.sort(lst);
		System.out.println("sorted orders="+lst);
		System.out.println("================");
		//System.out.println("sorted orders="+lst.get(2));
		//lst.add(2, 5000);  //can add any value between 2 elements
		System.out.println("sorted orders="+lst);*/
		
		//Using Array
		
		/*int[] arr1={10,5,20,100,50,2,70};
		Arrays.sort(arr1);
		System.out.println(Arrays.toString(arr1));
		*/
		
				/*//How can you remove only even/odd numbers from the list of numbers and only stay odd numbers?
		
				ArrayList<Integer> numbers=new ArrayList<Integer>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));
				numbers.removeIf(num->num%2==0);   //for odd just num!=0
				System.out.println(numbers);   //[1, 3, 5, 7, 9]
				
				//how to get sublist from the another list
				
				ArrayList<Integer> sublist=new ArrayList<Integer>(numbers.subList(2, 3));
				System.out.println(sublist);   // it will give [5]
				
				//How to retain one value having manytime repeated in the array?
				
				ArrayList<String> numbers1=new ArrayList<String>(Arrays.asList("QA","Selenium","Test","QA"));
			    numbers1.retainAll(Collections.singleton("QA"));
			    System.out.println(numbers1);*/
		
		// How to synchronize arrayList in java?
				 //ArrayList is not synchronized but we can synchronize it using below methods
				 //Collections.synchronizedList()  - return sysnchronized list
				 //copyOnWriteArrayList - class- Thread safe varient of arraylist
		
		
		/*List<String> names=Collections.synchronizedList(new ArrayList<String>());
		names.add("Ritesh");
		names.add("Asmita");
		names.add("Pratham");
		
		//add and remove- we dont need explicit synchronization
		// to fetch the values we need explicit synchronization
		
		synchronized (names)
		{
			Iterator<String> itr=names.iterator();
			while(itr.hasNext())
			{
				System.out.println(itr.next());
			}
			
		}*/
		
		/*CopyOnWriteArrayList<String> emplist=new CopyOnWriteArrayList<String>();
		emplist.add("Ritesh");
		emplist.add("Asmita");
		emplist.add("Pratham");
		
		Iterator<String> itr=emplist.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}*/
		
		
		//how to get distinct list from the arrayList or how to remove duplicate values from the arrayList, using LinkedHashSet and Stream
		
		/*ArrayList<Integer> numbers=new ArrayList<Integer>(Arrays.asList(1,2,3,4,3,5,6,6,7,8,2,9,1,10));
		LinkedHashSet<Integer> lst=new LinkedHashSet<Integer>(numbers);
		ArrayList<Integer> disctict=new ArrayList<Integer>(lst);
		System.out.println(disctict);*/
		
		/*ArrayList<Integer> numbers=new ArrayList<Integer>(Arrays.asList(1,2,3,4,3,5,6,6,7,8,2,9,1,10));
		List<Integer> newlist=numbers.stream().distinct().collect(Collectors.toList());
		System.out.println(newlist);*/
		
		//compare two lists using sort and then equals
		
		ArrayList<String> l1=new ArrayList<String>(Arrays.asList("A", "B", "C", "D"));
		ArrayList<String> l2=new ArrayList<String>(Arrays.asList("B", "A", "C", "D"));
		
		Collections.sort(l1);
		Collections.sort(l2);
		
		System.out.println(l1.equals(l2));
		
		//compare two elements- find out additional elements
		
		ArrayList<String> l3=new ArrayList<String>(Arrays.asList("A", "B", "C", "D","E"));
		ArrayList<String> l4=new ArrayList<String>(Arrays.asList("B", "A", "C", "D","F"));
		
		l3.removeAll(l4);
		System.out.println(l3);  //E
		
		
		//Find out the missign elements
		
		ArrayList<String> l5=new ArrayList<String>(Arrays.asList("A", "B", "C", "D","E"));
		ArrayList<String> l6=new ArrayList<String>(Arrays.asList("B", "A", "C", "D","F"));
		
		l6.removeAll(l5);
		System.out.println(l6);  //F
		
		//find out the common elements
		
		ArrayList<String> l7=new ArrayList<String>(Arrays.asList("A", "B", "C", "D","E"));
		ArrayList<String> l8=new ArrayList<String>(Arrays.asList("B", "A", "C", "D","F"));
		
		l7.retainAll(l8);
		System.out.println(l7);
		
		
		
		
		
		
		

	}

}
