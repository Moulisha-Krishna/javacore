package Linked;
import java.util.*;
public class Trset {
public static void main(String[]args) {
TreeSet<Integer> marks=new TreeSet<>();
marks.add(20);
marks.add(40);
marks.add(60);
marks.add(80);
marks.add(100);
System.out.println("TreeSet:"+marks);
marks.first();
System.out.println(" First Marks:"+marks.first());
marks.last();
System.out.println("Last Marks:"+marks.last());
marks.higher(40);
System.out.println("Higher:"+marks.higher(40));
}
}
