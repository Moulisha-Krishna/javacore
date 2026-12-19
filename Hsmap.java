package Linked;
import java.util.*;
public class Hsmap {
public static void main(String[]args) {
	LinkedHashMap<Integer,String>map=new LinkedHashMap<>();
	map.put(10, "mom");
	map.put(20, "dad");
	map.put(30, "papa");
	System.out.println("Key values:"+map);
	System.out.println(map.containsValue("dad"));
	System.out.println(map.get(20));
	System.out.println(map.size());
	System.out.println(map.containsKey(30));
	System.out.println(map.getOrDefault(90,"not found"));
	System.out.println(map.remove(20));
	map.replace(10, "mother");
	System.out.println(map);
	map.clear();
	System.out.println(map.isEmpty());
	
}
}
