//Name: Rania Boateng Akoto | ID: 22438775 | Question 1
public class WalletTest {
    public static void main (String[] args){
        MoMoWallet w1 =new MoMoWallet("Rania", "0248659898", "2020");
        MoMoWallet w2= new MoMoWallet("Akosua Dampo ", "0571075076", "1900");

        //Valid and Invalid Deposit
        System.out.println("Valid deposit (8000): "+ w1.deposit(8000.0));
        System.out.println("Invalid deposit(-1000): "+ w1.deposit(-1000.0));

        //wrong PIN withdrawal.
        System.out.println("YOUR PIN IS WRONG:" + w1.withdraw(300.0, "0000"));

        //Successful withdrawal
        System.out.println("Withdrawal possible(400):" + w1.withdraw(400.0, "2020"));

        //Transfer bettew wallets.
        System.out.println("Transfer to w2(1200):"+ w1.transfer(w2, 1200.0, "2020"));

        //Withdraw larger than balance
        System.out.println("Balance is small, you can withdraw: "+ w1.withdraw(7000.0, "2020"));

        //withdrawal that breaks daily limits
        w1.deposit(10000.0);
        System.out.println("Your withdrawal exceeds daily limits(5000):"+ w1.withdraw(10000.0, "2020"));

        //Pin change.
        System.out.println("Pin Changed successfully:" + w1.changePin("2020", "2025"));
        System.out.println("Invalid Pin: "+ w1.changePin("2222", "42"));

        //Invalid phone number caught.
     try{
        new MoMoWallet("Fiifi", "25467351671", "3333");
     } catch (IllegalArgumentException e){
        System.out.println("Invalid phone number: "+ e.getMessage());
     }

     //printing both wallet at the end.
     System.out.println("Wallet 1: "+ w1);
     System.out.println("Wallet 2: "+ w2);
    }
    
}
