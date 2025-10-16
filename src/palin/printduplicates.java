package palin;

import java.util.HashSet;
import java.util.Set;

public class printduplicates {
	public static void main(String [] args) {
	String names[] = {"java","angular","cucumber","cucumber","java"};
	Set<String> store=new HashSet<String>();
	int count =0;
    for(String name:names) {
    	count=0;
    	if( store.add(name)==false) {
    		System.out.println(name);
    		count++;
    	}
    	
    }
    System.out.println(count);
}
}
//if()