import java.util.HashMap;

public class MapExample1 {

	public static void main(String[] args) {
		
		//no order - no indexing
		//sorting value --Key, Value <k,v>
		//Key not be duplicate
		
		HashMap<String,String> capitalMap = new HashMap<String,String>();
		
		capitalMap.put("India", "New Delhi");
		capitalMap.put("USA", "DC");
		capitalMap.put("UK", "London");
		capitalMap.put("UK", "London1");
		capitalMap.put(null, "Berlin");
		capitalMap.put(null, "LA");
		capitalMap.put("Rassia", null);
		capitalMap.put("France", null);
		
		
		System.out.println(capitalMap.get("USA"));  //DC
		System.out.println(capitalMap.get("Germony"));  //null
		System.out.println(capitalMap.get("UK"));  //London1
		System.out.println(capitalMap.get(null));   //LA
		System.out.println(capitalMap.get("France"));   //null
		
		//Iterator
		//contineu video 8 11.02 time
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
