public class FixedDepositAccount extends Account {

    private int tenureYears;
    private boolean matured;

    public FixedDepositAccount(int accountNumber,
                               double balance,
                               Customer customer,
                               int tenureYears,
                               boolean matured) {

        super(accountNumber, balance, customer);

        this.tenureYears = tenureYears;
        this.matured = matured;
    }

    @Override
    public void withdraw(double amount) {

        if(!matured) {

            throw new IllegalArgumentException(
                    "Premature withdrawal not allowed");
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

        return getBalance() * 0.07 * tenureYears;
    }

    @Override
    public String toString() {

        return "\n----- Fixed Deposit Account -----\n" +
                super.toString() +
                "\nTenure : " + tenureYears + " Years";
    }
}