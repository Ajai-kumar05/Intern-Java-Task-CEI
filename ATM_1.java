//encapsulation
class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + " | New Balance: " + balance);
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " | New Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
}

// polymorphism block
//using inherietence concept(parent class - BankAccount, Child class - SavingsAccount)
class SavingsAccount extends BankAccount {
    private double minBalance = 1000;  // Minimum balance 1000 in savings account

	// using constructor 
	// calling parent class elements to using super 
    public SavingsAccount(String accountNumber, String accountHolder, double balance) {
        super(accountNumber, accountHolder, balance);
    }
	
	//using overriding concept(parent and child class are same method name)
    public void withdraw(double amount) {
        if (getBalance() - amount >= minBalance) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn from Savings: " + amount + " | New Balance: " + getBalance());
        } else {
            System.out.println("Withdrawal denied!");
        }
    }
}


class CurrentAccount extends BankAccount {
    private double overdraftLimit = 5000;  // Extra withdrawal allowed onl y 5000

	// using constructor 
	// calling parent class elements to using super 
    public CurrentAccount(String accountNumber, String accountHolder, double balance) {
        super(accountNumber, accountHolder, balance);
    }

	
    public void withdraw(double amount) {
        if (getBalance() + overdraftLimit >= amount) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn from Current: " + amount + " | New Balance: " + getBalance());
        } else {
            System.out.println("Withdrawal denied! Exceeded overdraft limit.");
        }
    }
}


class Bank 
{
	public static void main(String[] args) 
	{
		BankAccount acc1 = new SavingsAccount("333", "Aswin", 5000);
        BankAccount acc2 = new CurrentAccount("777", "Kumar", 2000);

        // Using Polymorphism
        acc1.deposit(2000);
        acc1.withdraw(5500);  // Allowed
        acc1.withdraw(2000);  // Denied (min balance rule)

        System.out.println("----");

        acc2.deposit(3000);
        acc2.withdraw(11000);  //not allowed(exceeded overdraft limit)
        acc2.withdraw(5000);  //allowed
	}
}
