package Demo;

public class ReverseOfString {
	
	public static void main(String[]args) {
		String s ="MOhdSahil";
		
		int le =s.length();
		String  revStr="";
		for(int i=le-1;i>=0;--i) {
			
			revStr =revStr+s.charAt(i);
		}
		System.out.println("reverse of string  is  :"+revStr);
		
		String name  ="kamil sheikh";
		int leng=name.length();
		String rev = "";
		for(int j=leng-1;j>=0; j--) {
			
			rev=rev+name.charAt(j);
		}
		System.out.println("kamil sheikh reverse of  :"+rev);
		
		String GK ="JIshan sheikh";
		int gkleng =GK.length();
		String reverseGk ="";
		for(int g=gkleng-1;g>=0;--g) {
			
			reverseGk=reverseGk+GK.charAt(g);
			
		}
		
		System.out.println("reverse of Gishan sheikh is  :"+reverseGk);
		
		String shem ="shemush sheikh";
		int shemleng=shem.length();
		
		String shemreverse="";
		
		for(int i=shemleng-1;i>=0;--i) {
			shemreverse=shemreverse+shem.charAt(i);
			
		}
		System.out.println("reverse of shemush shekh is  :"+shemreverse);
		
		String Giya ="Giyan Sheikh";
		int giyaleng=Giya.length();
		String giyaReverse="";
		for(int i =giyaleng-1;i>=0;--i) {
			
			giyaReverse = giyaReverse+Giya.charAt(i);
		}
		System.out.println("giyan sheikhb reverse of : "+giyaReverse);
	}

}
