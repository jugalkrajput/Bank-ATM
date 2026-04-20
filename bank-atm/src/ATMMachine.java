import java.util.Scanner;

public class ATMMachine 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		AccountRepository repo = new AccountRepository();
		while(true)
		{
			System.out.println("\n🏦 =====  BANK ATM SYSTEM ===== 🏦");
			System.out.print("🔢 Enter Account Number: ");
			int accNo = sc.nextInt();
			Account account = repo.getAccount(accNo);
			if(account == null)
			{
				System.out.println("❌ Account does not exist.");
				continue;
			}
			if(account.isLocked())
			{
				System.out.println("🚫 This account is locked. Contact bank!");
				continue;
			}
			int attemps = 3;
			while(attemps > 0)
			{
				System.out.print("🔐 Enter PIN: ");
				int pinNo = sc.nextInt();
				if(pinNo == account.getPin())
				{
					System.out.println("\n✅ Login successful!");
					break;
				}
				attemps --;
				System.out.println("\n❌ Wrong PIN. Attempts left: "+attemps);
			}
			if(attemps == 0)
			{
				account.setLocked(true);
				repo.updateLock(accNo, true);
				System.out.println("🚫 Account locked due to multiple wrong attempts.");
				continue;
			}
			while(true)
			{
				System.out.println("\n📌 --- ACCOUNT MENU ---");
				System.out.println("1. View Blanace");
				System.out.println("2. Deposit Money");
				System.out.println("3. Withdraw Money");
				System.out.println("4. Display Account");
				System.out.println("5. Change Pin");
				System.out.println("6. Logout");
				System.out.print("👉 Enter your choice:");
				int choice = sc.nextInt();
				if(choice == 1)
					account.showBalance();
				else if(choice == 2)
				{
					System.out.print("💵 Enter amount to deposit:");
					int amt = sc.nextInt();
					account.deposit(amt);
				}
				else if(choice == 3)
				{
					System.out.print("💸 Enter amount to withdraw:");
					int amt = sc.nextInt();
					account.withdraw(amt);
				}
				else if(choice == 4)
				{
					account.showAccount();
				}
				else if(choice == 5) 
				{
					System.out.println("Enter old pin : ");
					int oldPin = sc.nextInt();
					System.out.println("Enter new pin : ");
					int newPin = sc.nextInt();
					account.changePin(oldPin, newPin);
				}
				else if(choice == 6)
				{
					System.out.println("\n👋 Logged out successfully.");
					break;
				}
				else
				{
					System.out.println("\n❌ Wrong choice. Try again!");
				}
			}
		}
	}
}
