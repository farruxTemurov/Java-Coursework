public class lab9M {
    public static void main(String[] args) {
        Account myAccount = new Account("Jane Oliver", 500, "PL1234567890");

        try {
            myAccount.transfer(200);

        } catch (NotEnoughMoneyException e) {
            System.out.println(e.getMessage());

        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());

        } finally {
            System.out.println("Current account balance: " + myAccount.getBalance());
        }
    }
}
