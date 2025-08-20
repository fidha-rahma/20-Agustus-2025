public class AccountTest {
    public static void main(String[] args) {
        SavingAccount sa0001 = new SavingAccount();
        sa0001.name = "Fidha";
        sa0001.balance = 5000;
        sa0001.deposit(1000);
        sa0001.balance += sa0001.calcInterest();
        sa0001.balance += 0.5;
        sa0001.displayCustomer();

        SavingAccount sa0002 = new SavingAccount();
        sa0002.name = "Zia";
        sa0002.balance = 9000;
        sa0002.deposit(2000);
        sa0002.balance += sa0002.calcInterest();
        sa0002.balance += 0.1;
        sa0002.displayCustomer();

        SavingAccount sa0003 = new SavingAccount();
        sa0003.name = "Zifa";
        sa0003.balance = 10000;
        sa0003.deposit(3000);
        sa0003.balance += sa0003.calcInterest();
        sa0003.balance += 0.3;
        sa0003.displayCustomer();




        

        


    }
    
}
