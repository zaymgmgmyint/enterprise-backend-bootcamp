package collections.map;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {
    static void main() {

        Map<String, Account> accounts = new HashMap<>(); // key: account number

        accounts.put("AC-101", new Account("AC-101", "Ethan", 500));
        accounts.put("AC-102", new Account("AC-102", "Maung", 1000));

        System.out.println("Get: " + accounts.get("AC-101"));
        System.out.println("No such key:" + accounts.get("AC-999"));
        System.out.println("Contain: " + accounts.containsKey("AC-102"));

        accounts.put("AC-101", new Account("AC-101", "Ethan", 700));
        System.out.println("Get: " + accounts.get("AC-101"));
        System.out.println("Account balance: " + accounts.get("AC-101").balance());

        for (Map.Entry<String, Account> entry : accounts.entrySet()) {
            System.out.println(entry.getKey() + " belong to " + entry.getValue().owner());
        }

        accounts.forEach((accNum, account) -> {
            System.out.println("* " + accNum + " belong to " + account.owner());
        });

    }
}
