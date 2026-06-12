package Encapsulation;

import java.util.Scanner;

public class BankController {
	public static Scanner sc=new Scanner(System.in);
	public static Bank b = new Bank();
	private static int c=0;
	public static  void doRegister() {
	System.out.print("Enter the ID");
	b.setId(sc.next());
	System.out.print("Enter the Password");
	b.setPwd(sc.next());
	System.out.println("****registration successfull***");
	}
	public static boolean isloginSuccess() {
	System.out.print("Enter the login id: ");
	String Id=sc.next();
	System.out.print("Enter login password");
	String password=sc.next();
	if(Id.equals(b.getId()) && password.equals(b.getPwd())) 
	return true;
	else
	return false;
	       }
	    public static void createAccount() {
		System.out.print("Name : ");
		sc.nextLine();
		b.setName(sc.next());
		System.out.print("phoneNumber :");
		b.setPhone(sc.nextLong());
		System.out.print("DOB :");
		b.setDob(sc.next());
     	sc.nextLine();
		System.out.println("Address : ");
		sc.nextLine();
		b.setAddress(sc.nextLine());
		b.setAccno(generateAccountnumber());
		b.setBal(10000);
		b.setIfsc("JSPD000123");
		System.out.println("Account Opened Sucessfully");
		}
	    public static String generateAccountnumber() {
	    	String acno = "18478";
	        long no = 568456 * ++c;
	        int i = 1;

	        while(i <= 6) {
	            acno += no % 10;
	            no /= 10;
	            i++;
	        }

	        return acno;
		
	    }
	    public static void passbook() {
		System.out.println("***JSP PASSBOOK**");
		System.out.println("=============================");
		System.out.println("Account Holder:"+b.getName());
		System.out.println("Account Number: " + b.getAccno());
		System.out.println("Balance: "+ b.getBal());
		System.out.println("IFSC:"+ b.getIfsc());
		System.out.println("phoneNumber:"+b.getPhone());
        System.out.println("DOB:" + b.getDob());
        System.out.println("address:"+ b.getAddress());
        System.out.println("*********");
	}	
	public static void checkBalance() {
		System.out.println("Enter pin: ");
		int pin = sc.nextInt();
		if(pin==b.getPin()) {
			System.out.println("Balance : Rs."+b.getBal() );}
		else {
			System.out.println("Incorrect pin");
	}}
	public static void moneyTransfer() {
	System.out.println("1.send Money\n2.Receive Money");
	int ch=sc.nextInt();
	switch (ch) {
	case 1 ->{
		System.out.println("Enter Amount :");
	double amount=sc.nextDouble();
	
	System.out.println("Enter pin: ");
	int pin = sc.nextInt();
	
	if(pin == b.getPin()){
		if(amount<=b.getBal()) {
			b.setBal(b.getBal()-amount);
			System.out.println("Transaction Successfull...");
		}
		else
		System.out.println("Insufficient Balance");
	}
	else
		System.out.println("Incorrect pin");
		}
	case 2->{
		System.out.println("Enter Account Number:");
		String Acnumber=sc.next();
		if(Acnumber.equals(b.getAccno())){
			System.out.println("Enter Amount: ");
			double amount = sc.nextDouble();
			b.setBal(b.getBal()+amount);
			System.out.println("Transaction Successful....");
	}else
		System.out.println("Invalid Account Number");
	}
   }
  }
         public static void generatePin() {
	     System.out.println("Account Number");
	     String acnumber=sc.next();
	     System.out.println("phone number:");
	     long ph = sc.nextLong();
	     if(acnumber.equals(b.getAccno()) && ph==b.getPhone()) {
		 System.out.println("New pin :");
		 int pin = sc.nextInt();
		 System.out.print("Confirm the pin: ");
		 int newpin=sc.nextInt();
		 if(pin==newpin) {
		b.setPin(newpin);
		System.out.println("Pin Generated Successfully....");
		}
		 else
		System.out.println("confirm pin doesn't match");}}
        public static void changePin() {
	    System.out.println("Current pin:");
	    int pin=sc.nextInt();
	    if(pin==b.getPin()) {
		System.out.println("New pin: ");
		b.setPin(sc.nextInt());
		System.out.println("Pin changed Successfully....");
	    }
	    else
		System.out.println("Current pin Doesn't matched.....");
	  }

}