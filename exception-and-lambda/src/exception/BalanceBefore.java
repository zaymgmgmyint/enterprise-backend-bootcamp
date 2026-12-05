package exception;

public class BalanceBefore {
    static void main() {

        int total = getBalance("AC-101") + getBalance("AC-999");
        System.out.println("Total: " + total);
    }

    static int getBalance(String number) {
        if (number.equals("AC-101")) {
            return 500;
        }
        return -1; // -1 mean "not found"
    }
}
