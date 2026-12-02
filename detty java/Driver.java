 import java.util.Scanner;
public class Pizza {
public static void main(String[] args) {
  Scanner input = new Scanner(System.in);
System.out.println("How many packages did you deliver: ");
int packages = input.nextInt();
String answer = pizzaDiliveries(packages);
System.out.println(answer);


}
  public static String pizzaDiliveries(int packages){

int initialPay = 5000;
int finalPay = 0;
if (packages < 0 || packages > 100) {
  System.out.println("You entered the wrong result");
}
else if (packages >= 70) {
     finalPay = (packages * 500) + initialPay;
    }
else if (packages >= 60 && packages <= 69 ) {
     finalPay = (packages * 250) + initialPay;
    }
else if (packages >= 50 && packages <= 59 ) {
     finalPay = (packages * 200) + initialPay;
    }
else if ( packages < 50 ) {
     finalPay = (packages * 160) + initialPay;
    }
return ("Your Final pay for delivering " + packages + " packages is " + finalPay );

}
}
