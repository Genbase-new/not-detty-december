
public class ChristmasSong {
public static void main(String[] args) {
    String[] position = {"first", "second", "third", "fourth", "fifth", "sixth","seventh", "eighth", "ninth", "tenth", "eleventh", "twelfth"};

    
        for (int index = 0; index < position.length; index++) {
            System.out.printf("On the %s day of Christmas,%n", position[index]);
            System.out.println("my true love gave to me");
            gifts(index);
            System.out.println();
        }
    }

   
    public static void gifts(int daysGift) {
        switch (daysGift) {
            case 11: System.out.println("Twelve drummers drumming");
            case 10: System.out.println("Eleven pipers piping");
            case 9: System.out.println("Ten lords a-leaping");
            case 8:  System.out.println("Nine ladies dancing");
            case 7:  System.out.println("Eight maids a-milking");
            case 6:  System.out.println("Seven swans a-swimming");
            case 5:  System.out.println("Six geese a-laying");
            case 4:  System.out.println("Five golden rings");
            case 3:  System.out.println("Four calling birds");
            case 2:  System.out.println("Three french hens");
            case 1:  System.out.println("Two turtle doves");
            case 0:
               if (daysGift == 0) {
                    System.out.println("A partridge in a pear tree");
                } 
                else {
                    System.out.println("And a partridge in a pear tree");
                }
        }
    }
}
