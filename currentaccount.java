public class CurrentAccount extends Account {

    public CurrentAccount(int accountNumber,
                          double balance,
                          Customer customer) {

        super(accountNumber, balance, customer);
    }

    @Override
    public void withdraw(double amount) {

        if(amount <= 0) {
            throw new IllegalArgumentException("Invalid Amount");
        }

        if(amount > getBalance()) {
            throw new IllegalArgumentException(
                    "Insufficient Balance");
        }

        setBalance(getBalance() - amount);

        System.out.println("Withdrawal Successful");
    }

    @Override
    public double calculateInterest() {

        return getBalance() * 0.02;
    }

    @Override
    public String toString() {

        return "\n----- Current Account -----\n" +
                super.toString();
    }
}