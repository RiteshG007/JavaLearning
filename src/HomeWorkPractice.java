import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class HomeWorkPractice {
	public static void main (String[] args)	{
		
		
		String str = "My name is Ritesh Gedam";
		str = str.toLowerCase().replaceAll(" ", "");
		
		Map<Character,Integer> map = new HashMap<>();
		
		for(int i=0; i<str.length(); i++)
		{
			char ch = str.charAt(i);
			
			if(map.containsKey(ch))
			{
				map.put(ch, map.get(ch)+1);
			}
			else
			{
				map.put(ch, 1);
			}
			
		}
		
		for(Map.Entry<Character, Integer> entry : map.entrySet())
		{
			System.out.println(entry.getKey() + ":" +entry.getValue());
		}
		
		
		
		
		
		
		
		
		
		
		
		
	}
	

}
