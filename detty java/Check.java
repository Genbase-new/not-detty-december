public class Check{
	
	public static int Largest(int [] number){
	int largest = 0;
	int secondLargest=0;
	for (int index = 1; index< number.length; index++){
		if (number[index] > largest){
			 secondLargest=largest;
			 largest=number[index];
	}
	  else if(number[index] > secondLargest){
	   secondLargest= number[index];
	  }
		
	}

	return secondLargest;	
}
  public static int Largest(int number,int number2, int number3){
  int[] numbersNow= {number,number2,number3};
  
 return Largest(numbersNow);

}
}
