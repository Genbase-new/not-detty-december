import java.util.Arrays; 
public class RemoveDuplicate{
public static void main(String[] args){
int [] numbers={1,2,3,4,5,2,4,8,9};
  System.out.println(Arrays.toString(removeDuplicate(numbers)));
}
    public static int[] removeDuplicate(int[] numbers) {
        int[] unique = new int[numbers.length];
        int count = 0;

        for (int index = 0; index < numbers.length; index++) {
            int match = 0;
            for (int counter = 0; counter < count; counter++) {
                if (unique[counter] == numbers[index]) {
                    match++;
                }
            }
            if (match == 0) {
                unique[count] = numbers[index];
                count++;
            }
        }

        int[] result = new int[count];
        for (int index = 0; index < count; index++) {
            result[index] = unique[index];
        }
        return result;
    }
}

