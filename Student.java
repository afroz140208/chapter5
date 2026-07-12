package Ch5;
import java.util.Scanner;

public class Student {
	String name;
	int rollno;
	double mark;
	public Student ( String name, int rollno, double mark) {
		this.name =name;
		this.rollno=rollno;
		this.mark=mark;
		
		
			
		}
	public Student(Student other) {
		this.name=other.name;
		this.rollno=other.rollno;
		this.mark=other.mark;
	}
	

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.println("enter name :");
		String name=sc.nextLine();
	    System.out.println("enter rollno :");
		int rollno=sc.nextInt();
		System.out.println("enter mark :");
		double mark=sc.nextDouble();
		Student s1=new Student(name,rollno,mark);
		Student s2=new Student(s1);
		System.out.println("name :"+ s1.name+ "rollno :"+ s1.rollno + " mark :"+ s1.mark );
		System.out.println("name :"+ s2.name+ "rollno :"+ s2.rollno + " mark :"+ s2.mark );
		sc.close();
		
			
		
	}

}
