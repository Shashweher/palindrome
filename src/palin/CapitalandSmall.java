package palin;

public class CapitalandSmall {
//find count of capital and small letters in string
	public static void main(String [] args) {
		String st="ALanKAr Is";
		int ls=0,up=0,bs=0;
		for(int i=0;i<st.length();i++) {
			char ch=st.charAt(i);
			if(ch>='A' && ch<='Z') {
				up++;
				
			}
			if(ch>='a' && ch<='z') {
				ls++;
				
			}
			
			if(ch==' ') {
				bs++;
			}

		}
		System.out.println(ls);
		System.out.println(bs);
		System.out.println(up);
		
		
	}
}
