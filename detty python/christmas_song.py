position = ["first", "second", "third", "fourth", "fifth", "sixth","seventh", "eighth", "ninth", "tenth", "eleventh", "twelfth"]


gifts = ["A partridge in a pear tree", "Two turtle doves", "Three french hens", "Four calling birds", "Five golden rings", "Six geese a-laying", "Seven swans a-swimming","Eight maids a-milking","Nine ladies dancing","Ten lords a-leaping","Eleven pipers piping","Twelve drummers drumming"]

for day in range(1,13):
    print(f"On the {position[day-1]} day of Christmas")
    print("my true love gave to me")
    for index in range(day-1,-1,-1):
        if index == 0 and day == 1:
            print("A partridge in a pear tree")
        elif index == 0:
            print("And a partridge in a pear tree")
        else:
            print(gifts[index])
    print()
