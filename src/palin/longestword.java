package palin;


public class longestword {
	  public String findLongestWord(String sentence) {
	        if (sentence == null || sentence.trim().isEmpty()) {
	            return "";
	        }

	        String[] words = sentence.trim().split(" ");
	        String longestWord = "";
	        int maxLength = 0;
	        

	        for (String word : words) {
	            if (word.length() > maxLength) {
	                longestWord = word;
	                maxLength = word.length();
	            }
	        }

	        return longestWord;
	    }

	    public static void main(String[] args) {
	        PrintStream printStream = new PrintStream(null);
			// Test cases
	        printStream.println(findLongestWord("Java cava "));       // Output: awesome
	        System.out.println(findLongestWord(""));         // Output: coding
	        System.out.println(findLongestWord("Two same size words"));   // Output: words
	        System.out.println(findLongestWord("")); 
}
}