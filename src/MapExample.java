import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;


public class MapExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//HashMap<String,String> hm=new HashMap<String,String>();
		Map<String,String> hm=new HashMap<String,String>();
		//Map<String,String> hm=new LinkedHashMap<String,String>();
		
		hm.put("Name", "Narendra");
		hm.put("Party", "BJP");
		hm.put("Country", "India");
		hm.put("wife", null);
		hm.put(null, "Hmmm");
		
		System.out.println(hm.get("wife"));
		System.out.println(hm.get(null));
		
		System.out.println("===================");
		
		Set<String> keys=hm.keySet();
		for(String i:keys)
		{
		System.out.println(hm.get(i));
		}
		
		System.out.println("===================");
		
		for(Map.Entry m:hm.entrySet())
		{  
		  System.out.println(m.getKey()+" "+m.getValue()); 
		} 
		
		System.out.println("===================");
		
			//Fetching key  
	       System.out.println("Keys: "+hm.keySet());  
	       //Fetching value  
	       System.out.println("Values: "+hm.values());  
	       //Fetching key-value pair  
	       System.out.println("Key-Value pairs: "+hm.entrySet());
		
		

	}

}
