package palin;

public class maxdiff {
	 public static int maxDifference(int[] arr) {
	        if (arr == null || arr.length < 2) {
	            return 0; // No difference possible
	        }

	        int minElement = arr[0];
	        int maxDiff = arr[1] - arr[0];

	        for (int i = 1; i < arr.length; i++) {
	            int currentDiff = arr[i] - minElement;
	            if (currentDiff > maxDiff) {
	                maxDiff = currentDiff;
	            }

	            if (arr[i] < minElement) {
	                minElement = arr[i];
	            }
	        }

	        return maxDiff;
	    }

	    public static void main(String[] args) {
	        int[] arr = {2, 3, 10, 6, 4, 8, 1};
	        System.out.println("Maximum Difference: " + maxDifference(arr));
	    }
	}
	
	
