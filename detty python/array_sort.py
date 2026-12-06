def array_sorting(array):
    for index in range(len(array)):
        for indexx in range(len(array) - index - 1):
            if array[indexx] > array[indexx + 1]:
                array[indexx] = array[indexx] + array[indexx + 1]
                array[indexx + 1] = array[indexx] - array[indexx + 1]
                array[indexx] = array[indexx] - array[indexx + 1]
    return array


def merge_array(array1, array2):
    array1 = array_sorting(array1)
    array2 = array_sorting(array2)
    new_array = [None] * (len(array1) + len(array2))
    new_array_index = 0
    for index in range(len(array1)):
        new_array[new_array_index] = array1[index]
        new_array_index += 1
    for index in range(len(array2)):
        new_array[new_array_index] = array2[index]
        new_array_index += 1
    new_array = array_sorting(new_array)

    return new_array


array = [2, 6, 7, 8, 1]
array2 = [3, 6, 7, 5, 2, 4]
print(merge_array(array, array2))
