import java .util.*;
class account{
    String Name;
    int Age;
    String Nationality;
    String Address;
    String Gender;
    long Accountno;
    long Balance=200000;
    void createaccount(){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter your name");
        Name= sc.nextLine();
        do{
            System.out.println("Enter your age");
            Age = sc.nextInt();
            sc.nextLine();
            if(Age<18){
                System.out.println("Not eligible to fill the form");
            } else {
                System.out.println("You are eligible to fill the form");
            }
        } while(Age<18);

        System.out.println("Enter your nationality");
        Nationality= sc.next();
        sc.nextLine();
        System.out.println("Enter your address");
        Address= sc.nextLine();
        System.out.println("Enter your gender");
        Gender= sc.nextLine();
        System.out.println("Enter your accountno");
        Accountno= sc.nextLong();
        sc.nextLine();
        System.out.println("\n!! Congratulations your account has been created successfully !!\n");
        
    }
    void display(){
        System.out.println("\n-------Account Details-------\n");
        System.out.println("Name of account holder:"+Name);
        System.out.println("Age :"+Age);
        System.out.println("Nationality :"+Nationality);
        System.out.println("Address :"+Address);
        System.out.println("Gender :"+Gender);
        System.out.println("Accountno :"+Accountno);
        System.out.println("Currentbalance :"+Balance);
        
    }
}
class savings extends account{
    public Object sc;
    void deposite(){
        System.out.println("Enter the amount you want to deposite");
        Scanner sc = new Scanner(System.in);
        long amount = sc.nextLong();
        if (amount <= 0) {
            System.out.println("Enter valid amount");
        } else {
            Balance += amount;
            System.out.println(amount + " Is deposited successfully");
            System.out.println("Your current balance is :" + Balance);
        }
    }
void withdraw() {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the amount to withdraw");
    long amount = sc.nextLong();
    if (amount <= 0) {
        System.out.println("Invalid amount withdrawal must be positive");
    } else if (amount > Balance) {
        System.out.println("Insufficient balance cannot withdraw");
    } else {
        Balance -= amount;
        System.out.println(amount + " Has been withdrawn from your account");
        System.out.println("Remaining balance is :" + Balance);
        }
    }
}   
public class bank {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        final savings S = new savings();

        while (true) {
            System.out.println("\n Enter the operation you want to perform");
            System.out.println("1. Create account");
            System.out.println("2. Display account information");
            System.out.println("3. Deposite money");
            System.out.println("4. Withdraw money");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    S.createaccount();
                    break;
                case 2:
                    S.display();
                    break; 
                case 3:
                    S.deposite();
                    break;    
                case 4:
                    S.withdraw();
                    break;
                case 5:
                    System.out.println(" !! Thank You for banking with us !!");
                    sc.close();
                    return;  
                default:
                    System.out.println("invalid choice");   
                    break;
            }
        }
    }
 }



