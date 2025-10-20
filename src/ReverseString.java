
public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub\
		
		String name ="Sahil";
		
		int leng = name.length(); // length value 5 
		String reverse ="";
		for(int i=leng-1;i>=0;i--) {
			reverse=reverse+name.charAt(i);
		}
	System.out.println("Reverse of  "+name+"  is : "+reverse);
	
	
		

	}

}
