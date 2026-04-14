import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;


public class SetExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//HashSet<String> set=new HashSet<String>();
		
	   // Set<String> lst=new HashSet<String>();
	    Set<String> lst=new LinkedHashSet<String>();
	    lst.add("Modi");
	    lst.add("Modi");
		lst.add("Shah");
		lst.add("Goyal");
		lst.add("Singh");
		
		
		Iterator<String> iter=lst.iterator();
		/*System.out.println(iter.next());
		System.out.println(iter.next());
		System.out.println(iter.next());
		System.out.println(iter.next());*/
		
		
		while(iter.hasNext())
		{
			System.out.println(iter.next());
		}
			
        
		/*for(String i:lst)
		{
			System.out.println(i);
		}*/
		
		
		
		
	}

}
