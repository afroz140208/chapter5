package Ch5;
import java.util.Scanner;
public class Car {
	String model;
	double price;
	public Car (String model,double price) {
		this.model=model;
		this.price=price;
		
	}
	public Car(Car other) {
		this.model=other.model;
		this.price=other.price;
	}
	

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter model :");
		String model=sc.nextLine();
		System.out.println("enter price");
		double price= sc.nextDouble();
		Car Car1 = new Car(model, price);
		Car Car2 = new Car(Car1);
		System.out.println("model :"+Car1.model+"price" + Car1.price);
		System.out.println("model :"+ Car2.model+"price "+ Car2.price);
		sc.close();
		
		
	

	}

}
