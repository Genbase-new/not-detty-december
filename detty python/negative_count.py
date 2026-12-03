def negativecounter(number):
    count = 0

    for index in range(len(number)):
        if number[index] < 0:
            count += 1

    return count


numbers = [2, 7, -10, -7, -67]
print("The negative numbers in this array is: " + str(negativecounter(numbers)))
