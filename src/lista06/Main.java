package lista06;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Account account;
		
		System.out.print("Enter account number: ");
		int auxAccountNumber = sc.nextInt();
		
		System.out.print("Enter account holder: ");
		sc.nextLine();
		String auxHolder = sc.nextLine();
		
		System.out.print("Is there na initial deposit (y/n)? ");
		char hasDeposit = sc.next().charAt(0);
		
		if (hasDeposit == 'y') {
			System.out.print("Enter initial deposit value: ");
			double initialDeposit = sc.nextDouble();
			account = new Account(auxAccountNumber, auxHolder, initialDeposit);
		} else {
			account = new Account(auxAccountNumber, auxHolder);
		}
		
		System.out.println("Account data: ");
		System.out.println(account);
		
		System.out.print("Enter a deposit value: ");
		double auxDeposite = sc.nextDouble();
		account.deposite(auxDeposite);
		
		System.out.print("Updated account data:");
		System.out.println(account);
		
		System.out.print("Enter a withdraw value: ");
		double auxWithdraw = sc.nextDouble();
		account.withdraw(auxWithdraw);
		
		System.out.print("Updated account data:");
		System.out.println(account);
		
		sc.close();

	}

}
