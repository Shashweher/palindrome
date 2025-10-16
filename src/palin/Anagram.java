package palin;

import java.util.Arrays;

public class Anagram {
	//Anagram is when two strings have same length and same characters.
	public static void main(String [] args) {
    String s1="LISTEN";
    String s2="SILENT";
    char [] arr=s1.toCharArray();  //convert string in arary
    char [] arr2=s2.toCharArray();
    if(arr.length!=arr2.length) {
    	System.out.println("not an anagram");
    System.exit(0);
    }
    Arrays.sort(arr);
    Arrays.sort(arr2);
    for(int i=0;i<arr.length;i++) {
    	if(arr[i]!=arr2[i]) {
    		System.out.println("not anaram");
    	}
    	
    	
    }
    
    System.out.println("anagram");
    
    
    
}

}
