public abstract class Account implements BankOperations {

    private int accountNumber;
    private double balance;
    private Customer customer;

    public Account(int accountNumber,
                   double balance,
                   Customer customer) {

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.customer = customer;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public Customer getCustomer() {
        return customer;
    }

    @Override
    public void deposit(double amount) {

        if(amount <= 0) {
            throw new IllegalArgumentException("Invalid Amount");
        }

        setBalance(getBalance() + amount);

        System.out.println("Deposit Successful");
    }

    // Method Overloading
    public void deposit(double amount, String remarks) {

        deposit(amount);

        System.out.println("Remarks: " + remarks);
    }

    @Override
    public double checkBalance() {
        return balance;
    }

    public abstract double calculateInterest();

    @Override
    public String toString() {

        return customer +
                "\nAccount Number : " + accountNumber +
                "\nBalance : " + balance;
    }
}