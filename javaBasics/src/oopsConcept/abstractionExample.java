package oopsConcept;

public class abstractionExample {
    public static void main(String[] args) {

        BankAccount B1 = new BankAccount(2586395L, 1000);
        System.out.println(B1.Account_Number);
        System.out.println(B1.Available_Balance);
        B1.withdraw(100);
        System.out.println(B1.Available_Balance);
    }
}


    class Bank{
        String BankName;
        String IFSC_Code;
    }
    class BankAccount extends Bank{
        Long Account_Number;
        String UserName;
        int Available_Balance;
        BankAccount(Long Account_Number, int Available_Balance){
            this.Account_Number = Account_Number;
            this.Available_Balance = Available_Balance;
        }
        void withdraw(int amount){
            if(amount <= Available_Balance) {
                System.out.println(amount + " Withdraw Successfully");
                Available_Balance = Available_Balance - amount;
            }
            else {
                System.out.println("Insufficient Balance");
            }
        };
        int check_balance(){
            return Available_Balance;
        }
    }

