package Encapsulation;

public class BankUser {
	public static void main(String[] args) {
	boolean check = true; 
		while(check) {
			System.out.println("1. Register\n2. Login\n3. Exit");
			int ch = BankController.sc.nextInt();
			switch (ch) {
			case 1 -> {
				BankController.doRegister();
			}
			case 2 -> {
				if (BankController.b.getId()!= null) {
					
				
					if(BankController.isloginSuccess()) {
						System.out.println("**** Welcome To HDFC Bank ****");
						boolean log =true;
						while (log) {
							System.out.println("1. Open Account\n2. Passbook\n3. check Balance"
									+ "\n4. money Transfer\n5. Generate Pin\n6. change Pin\n7. logout");
							ch = BankController.sc.nextInt();
							switch (ch) {
							case 1 -> {
								BankController.createAccount();
							}
							case 2 -> {
								BankController.passbook();
							}
							case 3 -> {
								BankController.checkBalance();
							}
							case 4 -> {
								BankController.moneyTransfer();
							}
							case 5 -> {
								BankController.generatePin();
							}
							case 6 -> {
								BankController.changePin();
							}
							case 7 -> {
								log = false;
								System.out.println("Logout Successfull ...");
							}
							}
						}
						}	else
						System.out.println("Invalid Credential ...");
						}
						else {
							
						}

					System.out.println("User Not Found ... Please Do Register ...");
				}
				case 3 -> {
					check = false;
					System.out.println("Thank You ...");
					}
				}
			}
		}
	}	