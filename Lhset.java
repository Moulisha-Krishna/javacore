package Linked;
import java.util.*;//if we know initial value,final we can use for loop,either for each.
public class Lhset {
	public static void main(String[]args) {
	HashSet<String> name=new HashSet<>();
	name.add("mouli");
	name.add("ravi");
	name.add("raju");
	name.add("lisha");
	System.out.println("Name1:" +name);
	//name.clear();
	//System.out.println("Name2:" +name);
	for(String s:name) {
		System.out.println(s);
	}
	}
	}
