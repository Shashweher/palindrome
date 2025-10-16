package palin;

public class ReverseEndString {
public static void main(String [] args) {
	String st ="My name is Shashwat";
	     String [] words    =st.split(" ");
	     StringBuilder result =new StringBuilder();
	     for(String word:words) {
	    	 if(word.contains("Shashwat")) {
	    		 String reversed =new StringBuilder(word).reverse().toString();
	    		
	    		 result.append(reversed);
	    	 }
	    	 else {
	              result.append(word);
	    	 }
	    	 result.append(" ");
	    	 
	    	 
	     }
	    	 
	    	 System.out.println(result.toString().trim());
	     
	
	
	
	
	
	
}
}
