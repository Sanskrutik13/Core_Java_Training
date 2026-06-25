package com.mmcoe.bank;

public class TestAccounts {
   public static void main(String[] args) {
	Accounts ac=new Accounts(5000);
	System.out.println(ac); //bal:5000 OD:10000;
	
	try {
		ac.withdraw(50000);
	} catch (BalanceException e) {
		
//		e.printStackTrace();//developers ->Troubleshooting
//		System.out.println(e);//Logging ->Audit System behaviour
		System.out.println(e.getMessage());//End user
	}
	
//	ac.withdraw(3000);
//	System.out.println(ac);
//	
//	ac.withdraw(7000);
//	System.out.println(ac);
//	
//	ac.deposite(2000);
//	System.out.println(ac);
//	
//	ac.deposite(5000);
//	System.out.println(ac);
}
}
