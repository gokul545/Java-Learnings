package regex;

import java.util.HashMap;

public class MapDemo {
	public static void main(String[] args) {
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		
		System.out.println("Hello for git");
		
		map.put("English", 95);
		map.put("Tamil", 100);
		map.put("Maths", 87);
		map.put("Science",99);
		System.out.println(map);
		
		System.out.println(map.get("Maths"));
		
		map.remove("Science");
		
		System.out.println(map.get("Science"));
		
		
		System.out.println(map.containsKey("Social"));
		System.out.println(map.containsKey("Tamil"));
		
		System.out.println(map.containsValue(100));
		
		System.out.println(map.size());
		
		System.out.println(map.isEmpty()); // false
		
		System.out.println(map.keySet());
		
		System.out.println(map.values());
		
		
		for (var entry : map.entrySet()) {

		    System.out.println(
		        entry.getKey() + " : " + entry.getValue()
		    );
		}	
	}
}
