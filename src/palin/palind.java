package palin;

public class palind {

	public static void main(String[] args) {
int n = 146,reversed=0,remainder,orignal;
orignal=n;
while(n != 0) {
	remainder=n%10;
	reversed=reversed*10+remainder;
	n/=10;
}
	if(orignal==reversed)
	{
		System.out.println("yes it is palindrome"+orignal);
	}
	else {
		System.out.println("not a palindrome"+orignal);
	}

	}
	
}
