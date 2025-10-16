package palin;

import java.util.Arrays;

public class ZeroEnd {
public static void main(String [] args) {
	int arr[] = {0,5,6,0,9,0,0,6,7};
	int index=0;
	for(int i=0;i<arr.length;i++) {
		//for non zero element
		if(arr[i]!=0) {
			arr[index++]=arr[i];
		}
		
		//for zeros
		
		}
		
	while(index<arr.length) {
		arr[index++]=0;
		
	}
		System.out.println(Arrays.toString(arr));
		
	
	
	
	
	
	
}
	
	
	
	
	
	
	
	
	
}
