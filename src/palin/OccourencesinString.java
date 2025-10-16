package palin;

import java.util.HashMap;
import java.util.Map;

public class OccourencesinString {
	public static void main(String [] args) {
		String st ="abakbacac"; 
		char [] arr=st.toCharArray();
		int count=0;
	    Map<Character,Integer> mp= new HashMap<>();	
	    for(int i=0;i<arr.length;i++) {
	    	count=0;
	    	for(int j=0;j<arr.length;j++) {
	    		if(arr[i]==arr[j]) {
	    			count++;
	    		}
	    		
	    	}
	    	mp.put(arr[i],count );
	    
	    }
		
		
    	System.out.println(mp);

		
		
		
	}
	
	
	
	
	
	

}
