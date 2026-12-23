// Camila Awurakua Nelson
// 22433208
// Question 1: Encapsulation
public class WalletTest {
    public static void main(String[] args){
        MoMoWallet Jessica = new MoMoWallet( "Jessica Neves", "0506332441", "2234");
        MoMoWallet Alessandra = new MoMoWallet("Alessandra James", "0245667431", "1040");

        System.out.println("Deposit 300:    " + Jessica.deposit(300));
        System.out.println("Deposit -5:   " + Jessica.deposit(-5));
        System.out.println("Balance:        " + Jessica.getBalance());

        System.out.println("Withdraw 50:   " + Jessica.withdraw(50, "3321"));

        System.out.println("Withdraw 75:   " + Jessica.withdraw(75, "2234"));
        System.out.println("Balance:    " + Jessica.getBalance());

        System.out.println("Transfer 25:    "+ Jessica.transfer(Alessandra, 25, "2234"));
        System.out.println("Jessica's Balance now:     " + Jessica.getBalance());
        System.out.println(" Alessandra's balance now   " + Alessandra.getBalance());

        System.out.println("Alessandra Withdraw 100 (more than balance):    " + Alessandra.withdraw(100,"1040"));

        System.out.println("Deposit 6000:    " + Jessica.deposit(6000));
        System.out.println("Withdraw 4901 (exceeds daily limit):     " + Jessica.withdraw(4901, "2234"));

        System.out.println("Change 2234 -> 1818:       " + Jessica.changePin("2234", "1818"));


        System.out.println("Does old pin work?     " + Jessica.withdraw(45, "2234"));

        System.out.println("Does the new pin work  " + Jessica.withdraw(45, "1818"));

        System.out.println(" Change Pin to 144:    " + Jessica.changePin("1818", "144"));

        try {
            new MoMoWallet("Chloe Bourgois", "45243356354", "5678");
        }
        catch (IllegalArgumentException e ) {
            System.out.println("Invalid phone number");
        }

        System.out.println("Jessica's Final Wallet Details:   " + Jessica);
        System.out.println("Alessandra's Final Wallet Details:    " + Alessandra);

    }
}
