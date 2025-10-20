package Demo;

class Brothers{
	String Name ;
	int age;
	
	public Brothers(String name ,int Age) {

		age=Age;
		
		Name=name;
	}
	void Disply() {
		System.out.println("My Brother  name is "+Name+"  and "+" he is : "+age+" years old ");
	}
	
}
public class UseConstructorToAssignValues {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Brothers brothers = new Brothers("kamil", 30);
		brothers.Disply();
	}

}
