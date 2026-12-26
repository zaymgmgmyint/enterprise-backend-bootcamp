package streams;

import java.util.List;
import java.util.Optional;

public class OptionalDemo {

    record Account (String number, String owner){}

    // maybe there is a no result
    static Optional<Account> find(List<Account> accounts, String number) {
        return accounts.stream()
                .filter(account -> account.number.equals(number))
                .findFirst(); // maybe no account
    }

    static void main(String[] args) {
        List<Account> accounts = List.of(
                new Account("AC-101", "Mya"),
                new Account("AC-102", "Ko"));

        find(accounts, "AC-102")
                .ifPresent(account -> {
                    System.out.println(account.owner);
                });

        String owner = find(accounts, "AC-999")
                .map(Account::owner) // only run if an account is there
                .orElse("unknow"); // the value when it is empty
        System.out.println(owner);

        find(accounts, "AC-999")
                .ifPresentOrElse(
                        account -> {
                            System.out.println(account.owner);
                        },
                        () -> System.out.println("Unknow")
                );
    }
}
