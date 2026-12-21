# dcit201-assignment1-java-22433208
Q1: Encapsulation 
Explain why the class has no setBalance() and no getPin(), and what could go wrong if balance where public.

The MoMoWallet class does not have a getPin() method because a PIN is generally private. Thus, it would be innapropriate to allow other classes to access those pins because it holds the users private information.

The class does not have a setBalalnce() method because the balance can only be modified with the methods deposit(), transfer(), and withdraw(). If balance was public, it would give access to anyone to change manipulate a users balance. Making the wallet unsafe.

In Conclusion, encapsulation protects data in the wallet and gauranteed that all transactions follow the required rules and regulations.