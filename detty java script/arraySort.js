
const  arraySorting=function(array) {
  for (let index = 0; index < array.length; index++) {
    for (let indexx = 0; indexx < array.length - index - 1; indexx++) {
      if (array[indexx] > array[indexx + 1]) {
        array[indexx] = array[indexx] + array[indexx + 1];
        array[indexx + 1] = array[indexx] - array[indexx + 1];
        array[indexx] = array[indexx] - array[indexx + 1];
      }
    }
  }
  return array;
}

function mergeArray(array1, array2) {
  array1 = arraySorting(array1);
  array2 = arraySorting(array2);
  let newArray = new Array(array1.length + array2.length);
  let newArrayIndex = 0;
  for (let index = 0; index < array1.length; index++) {
    newArray[newArrayIndex] = array1[index];
    newArrayIndex++;
  }
  for (let index = 0; index < array2.length; index++) {
    newArray[newArrayIndex] = array2[index];
    newArrayIndex++;
  }
  newArray = arraySorting(newArray);

  return newArray;
}

const array = [2, 6, 7, 8, 1];
const array2 = [3, 6, 7, 5, 2, 4];
console.log(mergeArray(array, array2));

