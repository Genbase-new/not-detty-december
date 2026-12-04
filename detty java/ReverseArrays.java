import java.util.Arrays;
public class ReversedArrays{
public static void main(String[] args){
      String [] name  = {"basit","alao","oyeyemi"};
      
      System.out.println(Arrays.toString(reverseArrays(name)));
      
      
      }
      
      
      
 
 public static String[] reverseArrays(String[] texts){
 
 
 String[] reverse = new String[texts.length];
 
 
 for(int index=texts.length-1; index>=0; index-- ){
 

 reverse[texts.length-1-index]=texts[index];
  
 }
 
 
 
 
  return reverse;
 
 }
 
 }     
