package Ch5;
import java.util.Scanner;

	
public class Book_copyclass {
	String title;
	String name;
	public Book_copyclass( String title , String name) {
		this.title=title;
		this.name=name;
		
	
		
	}
	public Book_copyclass( Book_copyclass other ) {
		this.title=other.title;
		this.name=other.name;
		
		
	}
	

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.println(" enter the title : ");
		String title=sc.nextLine();
		System.out.println(" author name : ");
		String name=sc.nextLine();
		Book_copyclass b1= new Book_copyclass( title, name);
		Book_copyclass b2= new Book_copyclass( b1);
		System.out.println(" title : " + b1.title + " authour : " + b1.name);
		System.out.println(" title : " + b2.title + " authour : " + b2.name);
		sc.close();
		
		
		
		
		

}
}