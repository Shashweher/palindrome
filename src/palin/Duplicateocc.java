package palin;

import java.util.HashMap;
import java.util.Map;

public class Duplicateocc {
	public static void main(String [] args) {
String st="I a non-dastrogi";
int count=0;
 String result="";
Map<Character,Integer> hm =new HashMap<>();
for(int i=0;i<st.length();i++) {
	count=0;
	String ch=""+st.charAt(i);
	if(result.contains(ch)) {
		count++;
	}
	result+=ch;
	hm.put(st.charAt(i),count);
}
	System.out.println(hm);
	
	}
	
}
