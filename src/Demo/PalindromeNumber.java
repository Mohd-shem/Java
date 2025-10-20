package Demo;

public class PalindromeNumber {
	
	public static void main(String[]args) {
		
		  int num = 121;                // original number
	        int originalNum = num;         // store original for later comparison
	        int rev = 0;                   // variable to build reverse

	        while (num != 0) {

	            int digit = num % 10;      // last digit
	            rev = rev * 10 + digit;    // build reverse
	            num = num / 10;            // remove last digit
	        }

	        // check palindrome
	        if(rev == originalNum){
	            System.out.println(originalNum + " is a Palindrome");
	        } else {
	            System.out.println(originalNum + " is Not a Palindrome");
	        }
	        
	        int number = 1331;
	        int originalNumber = number;
	        int reverse =0;
	        while(number!=0) {
	        	int digites = number%10;
	        	reverse=reverse *10 +digites;
	        	number=number/10;
	        }
	        if(reverse==originalNumber) {
	        	System.out.println(originalNumber+  " is a palindrome");
	        	
	        }
	        else {
	        	System.out.println(originalNumber+"   is not palindrome");
	        }
	        	
		
		
	}

}
