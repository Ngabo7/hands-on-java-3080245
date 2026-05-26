package bank;

import java.util.Scanner;

import javax.security.auth.login.LoginException;

import bankexception.AmountException;

public class Menu {
  private Scanner scanner;

  public static void main(String[] args) {
    System.out.println("Bienvenue A la Banque KayeVoye");

    Menu menu = new Menu();
    menu.scanner = new Scanner(System.in);

    Customer customer = menu.authenticateUser();
    if (customer != null) {
      Account account = DataSource.getAccount(customer.getAccountId());
      menu.showMenu(customer, account);
    }
    menu.scanner.close();
  }

  private Customer authenticateUser() {
    System.out.println("Entrer le nom d'utilisateur");
    String username = scanner.next();

    System.out.println("Entrer le mot de passe");
    String password = scanner.next();

    Customer customer = null;
    try {
      customer = Authenticator.login(username, password);

    } catch (LoginException e) {
      // TODO: handle exception
      System.out.println("There was an error" + e.getMessage());
    }
    return customer;
  }

  private void showMenu(Customer customer, Account account) {
    int selection = 0;
    while (selection != 4 && customer.isAuthenticated()) {
      System.out.println("============================================");
      System.out.println("Selectionne une des options suivantes ");
      System.out.println("1: Depot");
      System.out.println("2: Retrait");
      System.out.println("3: Solde");
      System.out.println("4: Sortie");
      System.out.println("============================================");
      selection = scanner.nextInt();

      double amount = 0;

      switch (selection) {
        case 1:
          System.out.println("How much would you like to deposit?: ");
          amount = scanner.nextDouble();
          try {
            account.deposit(amount);
          } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
            System.out.println("Please try again.");
          }
          break;

        case 2:
          System.out.println("How much do you want to withdraw?");
          amount = scanner.nextDouble();
          try {
            account.withdraw(amount);
          } catch (AmountException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
          }
          break;

        case 3:
          System.out.println("Current balance: " + account.getBalance());
          break;

        case 4:
          Authenticator.logout(customer);
          System.out.println("Merci de votre confiance");
          break;

        default:
          System.out.println("Invalid option");
          break;
      }
    }
  }
}
