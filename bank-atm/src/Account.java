import java.util.Scanner;

public class Account 
{
	private int accountNo;
	private String holderName;
	private int amount;
	private int pin;
	private boolean locked =false;
	private AccountRepository repo = new AccountRepository();
	public Account() {}
	public Account(int accountNo, String holderName, int pin, int amount, boolean locked) 
	{
		this.accountNo = accountNo;
		this.holderName = holderName;
		this.amount = amount;
		this.pin = pin;
		this.locked = locked;
	}
	
	public void showAccount()
	{
		Account a = repo.getAccount(accountNo);
		System.out.println("\nAccount No      : "+a.accountNo);
		System.out.println("Holder Name     : "+a.holderName);
		System.out.println("Current Balance : ₹"+a.amount);
		pause();
	}
	
	public void showBalance()
	{
		amount = repo.getAmount(accountNo);
		System.out.println("\nCurrent balance is: ₹"+amount);
		pause();
	}
	
	public void deposit(int amt)
	{
		if(amt <= 0)
		{
			System.out.println("\n❌ Invalid amount!");
		}
		else
		{
			amount += amt;
			repo.updateAmount(accountNo, amt);
			System.out.println("\n✅ Deposit successful!");
		}
		pause();
	}
	
	public void withdraw(int amt)
	{
		if(amt <= 0)
		{
			System.out.println("\n❌ Invalid amount!");
		}
		else if(amt >= repo.getAmount(accountNo))
		{
			System.out.println("\n❌ Insufficient anount!");
		}
		else
		{
			amount -= amt;
			repo.updateAmount(accountNo, -amt);
			System.out.println("\n✅Withdraw successful!");
		}
		pause();
	}
	
	public int getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(int accountNo) {
		this.accountNo = accountNo;
	}
	public String getHolderName() {
		return holderName;
	}
	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}
	public int getAmount() {
		return amount;
	}
	public void setAmount(int amount) {
		this.amount = amount;
	}
	public int getPin() {
		return pin;
	}
	public void setPin(int pin) {
		this.pin = pin;
	}
	public boolean isLocked() {
		return locked;
	}
	public void setLocked(boolean locked) {
		this.locked = locked;
	}
	public void changePin(int oldPin, int newPin) 
	{
		if(oldPin == newPin)
		{
			System.out.println("\n❌Your new pin is same as old pin");
		}
		else if(oldPin == pin)
		{
			pin = newPin;
			repo.updatePin(accountNo, newPin);
			System.out.println("\n✅Pin changed successful!");
		}
		else
		{
			System.out.println("\n❌Your old pin is wrong");
		}
		pause();
	}
	private void pause()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Press enter to continue.");
		sc.nextLine();
	}
}
