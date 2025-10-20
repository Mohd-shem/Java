package Demo;
class Student{
	String name ;
	int age;
}


 class Main {

	public static void main(String[]args) {
		Student student = new Student();
		student.age=23;
		student.name="sahil";
		 System.out.println(student.name + " is " + student.age + " years old");
	}
}
