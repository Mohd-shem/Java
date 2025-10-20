package Demo;

class Calculator {
	int add(int a,int b) {
		
	return	a+b;
	
	}
}
public class ObjectMethodsAndParameters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator calculator = new Calculator();
	int result=	calculator.add(10, 15);
		System.out.println(result);

	}

}
