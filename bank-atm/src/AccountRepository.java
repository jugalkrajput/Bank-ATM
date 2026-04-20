import java.sql.*;

public class AccountRepository 
{

	public Account getAccount(int accNo) 
	{
		Account account = null;
		try
		{
			Connection cn = DbConnection.getConnection();
			PreparedStatement ps = cn.prepareStatement("select * from accounts where acc_no = ?");
			ps.setInt(1, accNo);
			ResultSet rst = ps.executeQuery();
			if(rst.next())
				account = new Account(accNo, rst.getString(2), rst.getInt(3), rst.getInt(4), rst.getBoolean(5));
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		}
		return account;
	}

	public void updateLock(int accNo, boolean b) 
	{
		try
		{
			Connection cn = DbConnection.getConnection();
			PreparedStatement ps = cn.prepareStatement("update accounts set locked = ? where acc_no = ?");
			ps.setBoolean(1, b);
			ps.setInt(2, accNo);
			ps.executeUpdate();
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		}
	}

	public int getAmount(int accNo) 
	{
		int amount = 0;
		try
		{
			Connection cn = DbConnection.getConnection();
			PreparedStatement ps = cn.prepareStatement("select amount from accounts where acc_no = ?");
			ps.setInt(1, accNo);
			ResultSet rst = ps.executeQuery();
			rst.next();
			amount = rst.getInt(1);
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		}
		return amount;
	}

	public void updateAmount(int accNo, int amount) 
	{
		try
		{
			Connection cn = DbConnection.getConnection();
			PreparedStatement ps = cn.prepareStatement("update accounts set amount = amount + ? where acc_no = ?");
			ps.setInt(1, amount);
			ps.setInt(2, accNo);
			ps.executeUpdate();
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		}
	}

	public void updatePin(int accNo, int newPin) 
	{
		try
		{
			Connection cn = DbConnection.getConnection();
			PreparedStatement ps = cn.prepareStatement("update accounts set pin_no = ? where acc_no = ?");
			ps.setInt(1, newPin);
			ps.setInt(2, accNo);
			ps.executeUpdate();
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		}
	}
	
}
