package Ch5;
import java.util.Scanner;

public class Bank_account {
	int accno;
	String name;
	double balance;
	public Bank_account( int accno, String name, double balance) {
		this.accno=accno;
		this.name=name;
		this.balance=balance;
		
	}
	public Bank_account(Bank_account other) {
		this.accno=other.accno;
		this.name=other.name;
		this.balance=other.balance;
		
	}

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter accno : ");
		int accno=sc.nextInt();
		sc.nextLine();
		System.out.println("enter name : ");
		String name=sc.nextLine();
		System.out.println("enter balance : ");
		double balance=sc.nextDouble();
		Bank_account b1=new Bank_account( accno , name , balance);
		Bank_account b2=new Bank_account(b1);
		System.out.println(" account number : " + b1.accno + "name : " + b1.name + " available balance : " + b1.balance);
		System.out.println(" account number : " + b2.accno + "name : " + b2.name + " available balance : " + b2.balance);
		sc.close();
		
		
		
		
	}

}
