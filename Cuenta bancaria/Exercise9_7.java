/*
 * Ejecicio 7 del capítulo 9 
 *
 * Descripción: Este programa crea una cuenta bancaría como objeto a partir de la clase "Account"
 * Los valores de los atributos ya estan definidos y son usados con los métodos
 * Se puede ver el saldo, el interes mensual y la fecha de creación, mediante los métodos de la clase Account
 *
 */
package Chapter_9;
public class Exercise9_7 {
    public static void main(String[] args) {
        //declara, crea y asigna la ref del objeto
        Account account1 = new Account(1122, 20000);
        Account.setAnnualInterestRate(4.5);

        //withdraw and deposit
        account1.withdraw(2500);
        account1.deposit(3000);

        System.out.printf("Balance: %.2f\nMonthly interest: %.2f\nDate created: %s",
                           account1.getBalance(), account1.getMonthlyInterest(), account1.getDateCreated());


    }
}

