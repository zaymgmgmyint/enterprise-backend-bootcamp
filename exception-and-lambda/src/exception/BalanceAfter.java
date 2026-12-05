package exception;

public class BalanceAfter {
    static void main() {

        int total = 0;
        try {
            String[] accounts = {"AC-101", "AC-999"};
            for (String account : accounts) {
                System.out.println("Account: " + account);
                total = getBalance(account);
            }
        } catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Total: " + total);
    }

    static int getBalance(String number) {
        if (number.equals("AC-101")) {
            return 500;
        }

        throw new AccountNotFoundException("Account not found!");
    }
}

