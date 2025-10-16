package palin;

import java.util.Scanner;

public class StringPalin {
public static void main(String [] args) {
	Scanner sc = new Scanner(System.in);
	String st=sc.next();
String org=st;
String rev="";
    for(int i=st.length()-1;i>=0;i--) {
      rev=rev+st.charAt(i);
    }
    
	if(org.equals(rev)) {
		System.out.println("it is palindrome");
	}
	else{
		System.out.println("not a palind");
	}
	
	
	
}
}
