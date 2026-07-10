public class Main {

    public static void main(String[] args) {

        try {

            Customer customer =
                    new Customer("C101",
                            "Rahul Sharma");

            System.out.println(
                    "Customer Registered Successfully");

            Account account =
                    new SavingsAccount(
                            100101,
                            50000,
                            customer);

            System.out.println(
                    "Account Created Successfully");

            account.deposit(5000);

            TransactionReceipt.generate(
                    account,
                    "Deposit",
                    5000);

            account.withdraw(3000);

            TransactionReceipt.generate(
                    account,
                    "Withdrawal",
                    3000);

            System.out.println(
                    "\nUpdated Balance : "
                            + account.checkBalance());

            System.out.println(
                    "\nInterest : "
                            + account.calculateInterest());

            System.out.println(account);

            // Search Account

            int searchAccNo = 100101;

            if(account.getAccountNumber()
                    == searchAccNo) {

                System.out.println(
                        "\nAccount Found");
            }
            else {

                System.out.println(
                        "\nAccount Not Found");
            }

        }
        catch (Exception e) {

            System.out.println(
                    "Error : " + e.getMessage());
        }
    }
}