/*
 * Creación de la clase Account para el ejercicio 7 del capítulo 9 (Exercise9_7 tiene el main)
 *
 * Descripción: El programa crea una clase que representa una cuenta bancaria.
 * Atributos: el ID que identifica al usuario, el saldo, la tasa de interés y 
 * fecha de creación de la cuenta.
 * También tiene un constructor por defecto y otro que recibe el ID y el saldo.
 *
 */ 
package Chapter_9;
import java.util.Date;
public class Account {
    private int id;
    private double balance;
    private static double annualInterestRate;
    private Date dateCreated;//solo declara la variable de ref (en este caso de instacia u objeto)

    //Constructores
    Account(){
        dateCreated = new Date();
        this.id = 0;
        this.balance = 0;
    }

    Account(int id, double balance){
        dateCreated = new Date(); //al crear el objeto de tipo Date, establece la hora actual, que
                                // puede utilizar los métodos de la clase Date (constructor por defecto) 
        this.id = id;
        this.balance = balance;
    
    }

    public int getId() {
        return this.id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public double getBalance() {
        return this.balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public static double getAnnualInterestRate() {
        return Account.annualInterestRate;
    }

    public static void setAnnualInterestRate(double annualInterestRate) {
        Account.annualInterestRate = annualInterestRate;
    }   

    public String getDateCreated() {
        return dateCreated.toString();
    }

    public double getMonthlyInteresRate() {
        return Account.annualInterestRate / 1200;
    }

    public double getMonthlyInterest() {
        return this.balance * getMonthlyInteresRate();
    }

    public void withdraw(double withdraw) {
        this.balance -= withdraw;
    }

    public void deposit(double deposit) {
        this.balance += deposit;
    }
}
