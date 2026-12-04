def remove_duplicate(numbers):
    unique = []
    for number in numbers:
        if number not in unique:
            unique.append(number)
    return unique
    
    
numbers=[1,2,3,4,5,2,3,4,9]
print(remove_duplicate(numbers))
