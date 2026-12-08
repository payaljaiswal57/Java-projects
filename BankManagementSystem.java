//Bank Management System
import java.util.Scanner;

//Custom exception classes
class InsufficientBalanceError extends Exception{
 InsufficientBalanceError(String msg){
  super(msg);
 }
}
class invalidAmt extends Exception{
 invalidAmt(String msg){
  super(msg);
 }
}

class accountDetails {
 int accNo;
 int Bal;
 int withD,dep;

  //constructor
  accountDetails(int accno,int bal){
  this.accNo=accno;
  this.Bal=bal;
  
 }

 //function with throw and throws 
 void dep(int dep) throws invalidAmt {  
  if(dep<=0) {
  throw new invalidAmt("Amount cannot be negative or zero!");
  }
  else{
   Bal+=dep;
   System.out.println("Amount Deposited Successfully!");
   System.out.println("Balance after deposit: "+Bal);

  }}
 void wd(int wd) throws InsufficientBalanceError{
  if(wd>Bal||wd==0) {
   throw new InsufficientBalanceError("Transaction failed due to insufficient balance!");
  }
  else{
   Bal-=wd;
   System.out.println("Amount Withdrawn Successfully!");
   System.out.println("Balance after withdraw: "+Bal);

  }}

  //display function
  void show() {
  System.out.println("Available Balance:"+Bal);
  System.out.println("Account Number: "+accNo);
  }
 }


public class BankManagementSystem {
public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);

  //Object creation and constructor call
  accountDetails a=new accountDetails(101,10000);
  int ch=0;

  //Menu
  while(ch!=4) {
  System.out.println("---Bank Management System---");
  System.out.println(" 1. Check Account Balance");
  System.out.println(" 2. Deposit Money");
  System.out.println(" 3. Withdraw money");
  System.out.println(" 4. Exit");
  System.out.print(" Enter your choice : ");
  ch=sc.nextInt();

  //Switch Cases with try-catch-finally blocks
  switch(ch) {
  case 1:a.show();
  break;
  case 2:System.out.println("Enter the Deposit Amount:");
  int d=sc.nextInt();
  try {
   a.dep(d);
  }catch(invalidAmt e) {
   System.out.println(e.getMessage());
  }
  finally {System.out.println("Transaction process completed!");}
  break;
  case 3:System.out.println("Enter the Withdrawal Amount:");
  int w=sc.nextInt();
  try {
   a.wd(w);
  }catch(InsufficientBalanceError e) {
   System.out.println(e.getMessage());
  }
  finally {System.out.println("Transaction process completed!");}
  break;
  case 4:System.out.println("Exiting....");
  break;
  default:System.out.println("Invalid choice....");

 }}

}}
