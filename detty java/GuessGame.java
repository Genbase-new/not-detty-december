import java.util.Scanner;
public class GuessGame{
public static void main(String[] args){
Scanner input= new Scanner(System.in);
int gameGuess=0;
int secretCode=21;
int count=0;
while(gameGuess!=secretCode){

	System.out.println("Enter your guess: ");
     	gameGuess=input.nextInt(); 
     	
     	if(gameGuess==secretCode){
     	
     	System.out.println("Yay, you got it right");
     	}
     	else if(gameGuess>secretCode){
     	
     	System.out.println("Opps,you had an higher guess");
     	}
     	else{
     	
     	System.out.println("Opps,you had an lower guess");
     	}



	


}












 }

}
