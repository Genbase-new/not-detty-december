public class Match{
    public static int IndexFind(int[] num, int match) {
        for (int index = 0; index < num.length; index++) {
            if (num[index] == match) {
                return index;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {12, 21, 34, 43, 56};
        System.out.println(IndexFind(numbers, 44));
        System.out.println(IndexFind(numbers, 56));
    }
}
