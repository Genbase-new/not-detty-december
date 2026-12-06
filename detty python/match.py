def index_find(num, match):
    for index in range(len(num)):
        if num[index] == match:
            return index
    return -1


numbers = [12, 21, 34, 43, 56]
print(index_find(numbers, 44)) 
print(index_find(numbers, 56))
