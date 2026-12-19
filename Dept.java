package Linked;
import java.util.LinkedHashMap;
public class Dept {
public static void main(String[]args){
LinkedHashMap<Integer, String> stdnt=new LinkedHashMap<>();
stdnt.put(101, "Rahul");
stdnt.put(102,"priya");
stdnt.put(103,"kiran");
stdnt.put(104,"sneha");
Object[] keys = stdnt.keySet().toArray();
for(int i=0;i<keys.length;i++) {
	Integer key=(Integer)keys[i];
	String value=stdnt.get(key);
	System.out.println("Id"+key+"Name"+value);
}
	
}
}
