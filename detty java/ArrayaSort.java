import java.util.Arrays;
public class ArrayaSort{

	public static int[] arraySorting(int[] array){
		for (int index = 0; index< array.length; index++){
			
			for (int indexx = 0; indexx<array.length-index-1; indexx++){
				if (array[indexx]>array[indexx+1]){
					array[indexx] = array[indexx] + array[indexx + 1];
					array[indexx + 1] = array[indexx] - array[indexx + 1];
					array[indexx] = array[indexx] - array[indexx + 1];
					
				}
			}
		}
		return array;
	}
	public static int[] mergeArray(int [] Array1,int[] Array2){
		 Array1 = arraySorting(Array1);
		 Array2 = arraySorting(Array2);
		int [] newArray = new int [Array1.length + Array2.length];
		int newArrayIndex= 0;
		for (int index = 0; index< Array1.length; index++){
			newArray[newArrayIndex] = Array1[index];
			newArrayIndex++;
		}
		for (int index = 0; index< Array2.length; index++){
			newArray[newArrayIndex] = Array2[index];
			newArrayIndex++;
		}
		 newArray = arraySorting(newArray);
		 
		 return newArray;
	
	}
	
	public static void main(String [] args){
		int[] array = {2,6,7,8,1};
		int [] array2 = {3,6,7,5,2,4};
		System.out.println(Arrays.toString(mergeArray(array,array2)));
	}
	
}
