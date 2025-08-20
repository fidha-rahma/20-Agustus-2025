public class SavingAccount {
    public double balance;
    public double interestRate = 0.01;
    public String name;

    public void deposit(int x){
        balance += x;

    }//end method deposit

    public double calcInterest(){
        return balance * interestRate;
    }
    public void displayCustomer() {
        System.out.println("Costumer: " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Rate: " + interestRate);
        System.err.println();
        
    }//end method displayCustomer
}//end class SavingAccount

   
