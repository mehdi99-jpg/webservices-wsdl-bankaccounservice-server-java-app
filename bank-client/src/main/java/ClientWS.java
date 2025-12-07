import proxy.BankAccountService;
import proxy.BankWs;

import java.util.Scanner;

public class ClientWS {
    public static void main(String[] args) {

        BankAccountService myProxy = new BankWs().getBankAccountServicePort();

        Scanner scanner = new Scanner(System.in);
        System.out.println("==================");
        System.out.println("CURRENCY CONVERSION (EUR to MAD)");
        System.out.println("==================");

        System.out.print("Enter amount in EUR: ");
        double euros = scanner.nextDouble();

        double result = myProxy.convertFromEuroToMad(euros);

        System.out.println("\nResult: " + euros + " EUR = " + result + " MAD");
        System.out.println("Exchange Rate: 1 EUR = 11 MAD");

        scanner.close();
    }
}
