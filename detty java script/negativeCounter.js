const negativecounter= function (number) {
  let count = 0;

  for (let index = 0; index < number.length; index++) {
    if (number[index] < 0) {
      count += 1;
    }
  }

  return count;
}

const numbers = [2, 7, -10, -7, -67];
console.log("The negative numbers in this array is: " + negativecounter(numbers));
