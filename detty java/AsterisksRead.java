import java.util.Scanner;
public class AsterisksRead{
	public static void main(String[] args){
Scanner input= new Scanner(System.in);

int number=0;
int count=0;
String stars = "";
while(number!=22){


System.out.print("enter your number: ");
number=input.nextInt();
if(number>1 && number<15){
count+=1;
  for(int rows=0; rows < number; rows++){
      stars += "*";
      }
      stars += "\n";
      }
else{
System.out.println("Enter valid number");
continue;
}    
}
System.out.print(stars);
	}
}

