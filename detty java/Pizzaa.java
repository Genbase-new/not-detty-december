import java.util.Scanner;
public class Pizzaa{
public static void main (String [] args){
Scanner input = new Scanner (System.in);
System.out.print("Enter the guest number: ");
int guestNumbers = input.nextInt();
int sapaSize = 4;
int smallMoney = 6;
int bigBoys = 8;
int odogwu = 12;

int boxNumbers=0;
int leftOvers=0;
int price=0;
String pizzaMenu=""" 
                         
                         Enter Pizza Types
                         1. Sapa Size
                         2. Small Money
                         3. Big Boys
                         4. Odogwu
      
                        """;
                         System.out.println(pizzaMenu);
			int pizzaMenuOption = input.nextInt();
			
switch (pizzaMenuOption){
				case 1 ->{
					if (guestNumbers % sapaSize == 0) {
					boxNumbers = guestNumbers / sapaSize;
					}
					
					else{
						boxNumbers = (guestNumbers / sapaSize) + 1;
					}
					leftOvers = (boxNumbers * sapaSize) - guestNumbers ;
					
					price = boxNumbers * 2500;
				
				}
				
				case 2 -> {
					if (guestNumbers % smallMoney == 0){
					boxNumbers = guestNumbers / smallMoney;
					}
					else{
						boxNumbers = (guestNumbers / smallMoney) + 1;
					}
					leftOvers = (boxNumbers * smallMoney) - guestNumbers ;
					
					price = boxNumbers * 2900;
					
				}
			case 3 ->{
					if (guestNumbers % bigBoys == 0){
					boxNumbers = guestNumbers / bigBoys;
					}
					else{
						boxNumbers = (guestNumbers / bigBoys) + 1;
					}
					leftOvers = (boxNumbers * bigBoys) - guestNumbers ;
					
					price = boxNumbers * 4000;
			
				}
				case 4 ->{
					if (guestNumbers % odogwu == 0) {
					boxNumbers = guestNumbers / odogwu;
					}
					else{
						boxNumbers = (guestNumbers/odogwu) + 1;
					}
					
					leftOvers = (boxNumbers * odogwu) - guestNumbers ;
					
					price = boxNumbers * 5200;
				  }
				default->{
				  System.out.println("Invalid input");
				}

			}
			System.out.println("The Number of boxes of pizza to buy " + boxNumbers);
			System.out.println("The left overs " + leftOvers ); 
			System.out.println("The price is  "+ price);
		}
	}
