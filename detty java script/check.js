const largest= function(number) {
  let largest = 0;
  let secondLargest = 0;

  for (let index = 1; index < number.length; index++) {
    if (number[index] > largest) {
      secondLargest = largest;
      largest = number[index];
    } else if (number[index] > secondLargest) {
      secondLargest = number[index];
    }
  }

  return secondLargest;
}

const numbers = [10, 3, 8, 5];
console.log(Largest(numbers));
