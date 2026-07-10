public class SavingsAccount extends Account {

    private final double MIN_BALANCE = 1000;

    public SavingsAccount(int accountNumber,
                          double balance,
                          Customer customer) {

        super(accountNumber, balance, customer);
    }

    @Override
    public void withdraw(double amount) {

        if(amount <= 0) {
            throw new IllegalArgumentException("Invalid Amount");
        }

        if(getBalance() - amount < MIN_BALANCE) {

            throw new IllegalArgumentException(
                    "Minimum balance should be maintained");
        }

        setBalance(getBalance() - amount);

        System.out.println("Withdrawal Successful");
    }

    @Override
    public double calculateInterest() {

        return getBalance() * 0.04;
    }

    @Override
    public String toString() {

        return "\n----- Savings Account -----\n" +
                super.toString();
    }
}