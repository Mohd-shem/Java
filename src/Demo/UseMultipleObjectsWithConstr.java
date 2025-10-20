package Demo;

 class Employee{
	String Name;
	double Salary;
	
	public Employee(String name,double salary) {
		// TODO Auto-generated constructor stub
		Name=name;
		Salary=salary;
	}
	public void m1() {
		System.out.println(Name + " earns ₹" + Salary);
	}
}
public class UseMultipleObjectsWithConstr {

	public static void main(String[] args) {
		Employee employee1 = new Employee("Nadeem",15800.50 );
		employee1.m1();
		
		Employee employee2 = new Employee("hamiyan",12500.80 );
		employee2.m1();

	}

}
