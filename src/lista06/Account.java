package lista06;

public class Account {
	public int accountNumber;
	public String holder;
	public double balance = 0;
	
	public final double TAX = 5;
	
	public Account(int accountNumber, String holder, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.holder = holder;
		this.balance = balance;
	}
	
	public Account(int accountNumber, String holder) {
		super();
		this.accountNumber = accountNumber;
		this.holder = holder;
	}
	
	public int getAccountNumber() {
		return accountNumber;
	}

	public String getHolder() {
		return holder;
	}

	public void setHolder(String holder) {
		this.holder = holder;
	}

	public double getBalance() {
		return balance;
	}
	
	public void deposite(double value) {
		balance += value;
	}
	
	public void withdraw(double value) {
		balance -= value + TAX;
	}

	public String toString() {
		return "Account "
				+ accountNumber
				+ ", Holder: "
				+ holder
				+ ", Balance: $ "
				+ String.format("%.2f", balance);
	}
	
}
