public class NegativeCount{
	public static void main (String[] args){
	int [] numbers = {2, 7, -10, -7, -67};
	System.out.println("The negative numbers in this array is: " + negativecounter(numbers));
	}
	
	public static int negativecounter(int [] number){
	int count = 0;
	
	for (int index = 0; index< number.length; index++){
	if(number[index] < 0){
		count+=1;
	}
	}
	
	return count;
	}
	}
