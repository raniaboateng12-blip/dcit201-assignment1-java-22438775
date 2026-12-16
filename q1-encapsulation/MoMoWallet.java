//Name: Rania Boateng Akoto |ID:22438775  |Question 1
public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT=5000.0;
    
    //Constructor for Momo Wallet.
    public MoMoWallet(String ownerName, String phoneNumber,String pin){
        
        if(phoneNumber == null || !phoneNumber.matches("0\\d{9}")){
            throw new IllegalArgumentException("Phone number must start from 0 and must be 10 digits");
        }
        if (pin == null || !pin.matches("\\d{4}")){
            throw new IllegalArgumentException("pin must be 4 digits");
        }
        this.ownerName=ownerName;
        this.phoneNumber=phoneNumber;
        this.pin=pin;
        this.balance=0.0;
        this.withdrawnToday=0.0;
        this.transactionCount=0;
    }
//boolean statement for deposit
    public boolean deposit(double amount){
        if (amount <= 0){
            return false;
        }else{
            balance += amount;
            transactionCount++;
            return true;
        }
    }
    //boolean statement for withdraw
     public boolean withdraw(double amount, String pin){
        if(pin == null || !this.pin.equals(pin)){
            return false;
        }else if (amount <=0){
            return false;
        }else  if (amount > balance){
            return false;
        }else if (withdrawnToday + amount > DAILY_LIMIT){
            return false;
        }else{
            balance -=amount;
            withdrawnToday += amount;
            transactionCount++;
            return true;
        }
        
            }
    //boolean statement for transfer
    public boolean transfer(MoMoWallet to, double amount, String pin){
        if (to == null || to == this){
            return false;
        }
        if (!withdraw(amount, pin)){
            return false;
        }
        return to.deposit(amount);
    }

    //boolean statement for change pin.
    public boolean changePin(String oldPin,String newPin){
        if(oldPin == null || !this.pin.equals(oldPin)){
            return false;
        }else if(newPin == null || !newPin.matches("\\d{4}")){
                return false;
            }else{ 
                this.pin = newPin;
                return true;
            }
        }
    // Getters.
    public String getOwnerName(){
        return ownerName;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }
    public double getBalance(){
        return balance;
    }
    public String getMaskedPhone(){
        return phoneNumber.substring(0,3) + "****" + phoneNumber.substring(7);
    }
    public int getTransactionCount(){
        return transactionCount;
    }

    // Override to return owner's name, masked phone number and balance.
    @Override
    public String toString(){
        return ownerName +" (" + getMaskedPhone() +"): GHS " + String.format("%.2f", balance);
    }

    }
    
     



