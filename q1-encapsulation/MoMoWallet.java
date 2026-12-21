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

    }
