package Ch5;

class hotel{
	void menu() {
		System.out.println("menu of this resort");
		
	}
	void display() {
	this.menu();
	System.out.println("biriyani");
	}
}

public class Current_class {

	public static void main(String[] args) {
		hotel h=new hotel();
		h.display();
		
		

	}

}
