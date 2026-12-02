import java.util.Scanner;
public class Lovers{
public static void main(String[] args){
Scanner input= new Scanner(System.in);
System.out.println("First lover,Enter numbers of petal: ");
int petals1=input.nextInt();
System.out.println("Second lover,Enter numbers of petal: ");
int petals2=input.nextInt();

boolean result=flowerPick(petals1,petals2);
System.out.println("Your relationship status is "+result);


}



public static boolean flowerPick(int number,int numbers){
boolean value=false;
if(number%2==0 && numbers%2!=0){
	value=true;
	}
if(number%2!=0 && numbers%2==0){
	value=true;
	}
	return value;


	
	




}













}

