package palin;

public class RemoveDuplicate {
public static void main(String [] args) {
	String str="PPPFFNFMF";
    String result="";
    for(int i=0;i<str.length();i++) {
    	  String sm  =""+str.charAt(i);
    	  if(result.contains(sm)) {
    		continue;
    	  }
    	result+=sm;
    	
    	
    }
    System.out.println(result);
}
}
