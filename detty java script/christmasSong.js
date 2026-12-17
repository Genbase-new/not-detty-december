 let position = ["first", "second", "third", "fourth", "fifth", "sixth","seventh", "eighth", "ninth", "tenth", "eleventh", "twelfth"];

    
        for (let index = 0; index < position.length; index++) {
            console.log("On the" +" "+ position[index] +"day of Christmas");
            console.log("my true love gave to me");
            gifts(index);
            console.log();
          
        }
    

   
    function gifts(daysGift) {
        switch (daysGift) {
            case 11: console.log("Twelve drummers drumming");
            case 10: console.log("Eleven pipers piping");
            case 9: console.log("Ten lords a-leaping");
            case 8:  console.log("Nine ladies dancing");
            case 7:  console.log("Eight maids a-milking");
            case 6:  console.log("Seven swans a-swimming");
            case 5:  console.log("Six geese a-laying");
            case 4:  console.log("Five golden rings");
            case 3:  console.log("Four calling birds");
            case 2:  console.log("Three french hens");
            case 1:  console.log("Two turtle doves");
            case 0:
               if (daysGift == 0) {
                    console.log("A partridge in a pear tree");
                } else {
                    console.log("And a partridge in a pear tree");
                }
                
                
        }
    }

