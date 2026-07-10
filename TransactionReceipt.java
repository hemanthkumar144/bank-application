public class TransactionReceipt {

    public static void generate(Account account,
                                String transactionType,
                                double amount) {

        System.out.println("\n----- RECEIPT -----");

        System.out.println("Account Number : "
                + account.getAccountNumber());

        System.out.println("Transaction : "
                + transactionType);

        System.out.println("Amount : "
                + amount);

        System.out.println("Available Balance : "
                + account.checkBalance());
    }
}