import java.util.Scanner;
public class Atm{
public static void main(String[] args){
Scanner input= new Scanner(System.in); 


int balance=1000;
boolean value=true;

while(value){


	String atmMenu="""
	
		ATM Menu
	1.Deposit
	2.Withdrawals
	3.Check Balance
	4.Exit
	""";
	 System.out.println(atmMenu);
	 
	 int atmMenuOption=input.nextInt();
	 
	 
	 switch(atmMenuOption){
	 case 1:
	 System.out.print("Enter amount to deposit:");
                    double deposit = input.nextDouble();
                    if (deposit > 0) {
                        balance += deposit;
                        System.out.println("Deposit successful, New balance is " + balance);
                    } else {
                        System.out.println("Insufficient Funds,deposit");
                    }
                    break;
    case 2:
    System.out.print("Enter amount you want to withdraw: ");
                    double withdrawal= input.nextDouble();
                    if (withdrawal <= 0) {
          System.out.println("You can't withdraw that amount");
                    } else if (withdrawal > balance) {
          System.out.println("Insufficient funds,Add money, Balance:" + balance);
                    } else {
                        balance -= withdrawal;
          System.out.println("Withdrawal successful,New balance:"+balance);
                    }
                    break;
    case 3:
                    System.out.println("Current balance: #" + balance);
                    break;
    case 4:
                    value = false;
                    System.out.println("Thank you!,Goodbye!,see you soon");
                    break;
                
        }
	 }


}
}


