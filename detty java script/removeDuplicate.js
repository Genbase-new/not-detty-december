const removeDuplicate= function (numbers) {
  const unique = new Array(numbers.length);
  let count = 0;

  for (let index = 0; index < numbers.length; index++) {
    let match = 0;
    for (let counter = 0; counter < count; counter++) {
      if (unique[counter] === numbers[index]) {
        match++;
      }
    }
    if (match === 0) {
      unique[count] = numbers[index];
      count++;
    }
  }

  const result = new Array(count);
  for (let index = 0; index < count; index++) {
    result[index] = unique[index];
  }
  return result;
}

console.log(removeDuplicate([1, 2, 3, 4, 5, 2, 4, 8, 9]));
// [ 1, 2, 3, 4, 5, 8, 9 ]
