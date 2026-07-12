package Ch5;
import java.util.Scanner;

public class Laptop {
	String company;
	double cost;
public Laptop( String company,double cost) {
	this.company=company;
	this.cost=cost;
	
}
public Laptop( Laptop other) {
	this.company=other.company;
	this.cost=other.cost;
	
}



	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter company :");
		String company=sc.nextLine();
		System.out.println("enter cost :");
		double cost=sc.nextDouble();
		Laptop l1=new Laptop(company,cost);
		Laptop l2=new Laptop(l1);
		System.out.println("company :"+ l1.company + "cost :"+ l1.cost);
		System.out.println("company :"+ l2.company + "cost :"+ l2.cost);
		sc.close();
		
		
		
		

	}

}
