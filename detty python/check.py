def largest(number):
    largest = 0
    secondLargest = 0

    for index in range(1, len(number)):
        if number[index] > largest:
            secondLargest = largest
            largest = number[index]
        elif number[index] > secondLargest:
            secondLargest = number[index]

    return secondLargest


numbers = [10, 3, 8, 5]
print(Largest(numbers))
