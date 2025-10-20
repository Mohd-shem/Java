package Demo;

public class ReverseOfNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num =12345;
		int rev =0;
		while(num!=0) {
			int rem=num%10;
			rev=rev*10+rem;
			num=num/10;
			
		}
		System.out.println("reverse of num is  : "+rev);
		
		int no = 98765;
		int reverse=0;
		while(no!=0) {
			int remeber=no%10;
			reverse=reverse*10+remeber;
			no=no/10;
		}
		System.out.println("reverse of  number  : "+reverse);

	}

}
