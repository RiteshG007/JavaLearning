import java.util.Hashtable;


public class HasTableExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Hashtable<String,String> hm=new Hashtable<String,String>();
		hm.put("Name", "Narendra");
		hm.put("Party", "BJP");
		hm.put("Country", "India");
		//hm.put("wife", null);
		//hm.put(null, "Hmmm");
		
		//System.out.println(hm.get("wife"));
		//System.out.println(hm.get(null));
		
		System.out.println(hm.get("Country"));
		
		
		
    
	}

}
