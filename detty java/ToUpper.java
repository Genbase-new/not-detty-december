import java.util.Arrays;
public class ToUpper{
public static void main(String[] args){
    
      
    System.out.print(toUppercase("the lord is good"));
        
      
      }
      
      public static String toUppercase(String word){
      
      char [] text= word.toCharArray();
      
      for(int index=0; index<text.length; index++){
      
	if(text[index] >='a' && text[index] <= 'z'){
      	
      	text[index]=(char)(text[index]-32);
      	
      	
      	}
      
      
      
     
      }
       return new String(text);
     } 
      
      }
