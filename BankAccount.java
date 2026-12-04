public class BankAccount{
	 private int accno;
	 private double balance;
	 static float roi;
	 static{
	 roi=4.3f;
	 }
	 
	 public BankAccount(){
	 }
	 public BankAccount(int accno,double balance){
		 this.accno=accno;
		 this.balance=balance;
	 }
	 public double calInterest(){
		 return balance*roi/100;
	 }
	 public static void updateRate(float newrate){
		 roi=newrate;
	 }
	 
	 public void display(){
		 System.out.println("accno:"+accno);
		 System.out.println("double:"+balance);
	 }
}
	 
		 