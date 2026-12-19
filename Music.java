package Linked;
import java.util.*;
public class Music {
	public static void main(String[]args) {
		LinkedList<String> play=new LinkedList<>();
		play.add("song 1");
		play.add("song 2");
		
		play.addFirst("first song");  
        play.addLast("last song");    
        System.out.println("Playlist: " + play);
        System.out.println("Now playing: " + play.removeLast());
        System.out.println("next: " + play);
    }
		}
		



	


