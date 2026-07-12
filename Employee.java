package Ch5;
class office{
	String name;
	double salary;
	

 office (String name ,int salary){
	this.name=name;
	this.salary=salary;
	
}
void display() { 
System.out.println("name : "+ name + "salary :"+salary);
}
}

public class Employee {

	public static void main(String[] args) {
		office o= new office(" anu",50000);
		o.display();
		
		
		
	}
		
}




