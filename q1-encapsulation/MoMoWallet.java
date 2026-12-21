// Camila Awurakua Nelson
// 22433208
// Question 1 : encapsulation

public class MoMoWallet {
        private String ownerName;
        private final String phoneNumber;
        private String pin;
        private double balance;
        private double withdrawnToday;
        private int transactionCount;

        public static final double DAILY_LIMIT = 5000.0;

        public MoMoWallet(String ownerName, String phoneNumber, String pin){
            if(!phoneNumber.matches("0\\d{9}")){
                throw new IllegalArgumentException();
            }
            if(!pin.matches("\\d{4}")){
                throw new IllegalArgumentException();
            }
            this.ownerName = ownerName;
            this.phoneNumber = phoneNumber;
            this.pin = pin;
            this.balance = 0;
        }

    public boolean deposit(double amount){
        if(amount <= 0){
            return false;
        }
        balance += amount;
        transactionCount ++;
        return true;
    }
    public boolean withdraw(double amount, String pin){
        if(!this.pin.equals(pin)){
            return false;
        }
        if(amount <= 0){
            return false;
        }
        if( amount > balance){
            return false;
        }
        if(withdrawnToday + amount > DAILY_LIMIT){
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount ++;
        return true;
    }


}

