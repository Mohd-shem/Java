package Demo;

class Car{
	String Name;
	String Colour;
	int price;
}

public class CreateMultipleObjectsOfOneClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c1 = new Car();
		c1.Name="creata";
		c1.Colour="White";
		c1.price=1600000;
		
		 System.out.println(c1.Name + " is " + c1.Colour +"  And price mini : "+c1.price);
		
		Car c2 = new Car();
		c2.Name="Maruti Suzuki Ertiga";
		c2.Colour=" bule";
		c2.price=800000;
		
		 System.out.println(c2.Name + " is " + c2.Colour +"  And price mini  : " +c2.price);

		
		Car c3 = new Car();
		c3.Name="Difender";
		c3.Colour="green";
		c3.price =9000000;
		
		 System.out.println(c3.Name + " is " + c3.Colour +"  And price mini : "+c3.price);

		
		Car c4 = new Car();
		c4.Name="thar";
		c4.Colour="black";
		c4.price=2400000;
		 System.out.println(c4.Name + " is " + c4.Colour +"  And price mini : "+c4.price);

		
		Car c5 = new Car();
		c5.Name="Brezza";
		c5.Colour="creame";
		c5.price=1200000;
		
		 System.out.println(c5.Name + " is " + c5.Colour +"  And price mini : "+c5.price);

		
		Car c6 = new Car();
		c6.Name="Swift";
		c6.Colour="red ";
		c6.price=1000000;
		 
		 System.out.println(c6.Name + " is " + c6.Colour +"  And price mini : "+c6.price);

		
		
	}

}
