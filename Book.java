package Ch5;

class library{
	String name;
	double price;
	
	
	library(){
		this("harry potter",500);
		System.out.println("in this library");
		
	}
	library( String name,double price){
		this.name=name;
		this.price=price;
	}
	void display() {
		System.out.println("this book :"+ name + "costs : "+ price);
	}
}


public class Book {

	public static void main(String[] args) {
		library l= new library();
		l.display();
		
	}

}
