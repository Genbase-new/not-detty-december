const indexFind= function (num, match) {
  for (let index = 0; index < num.length; index++) {
    if (num[index] === match) {
      return index;
    }
  }
  return -1;
}

const numbers = [12, 21, 34, 43, 56];
console.log(indexFind(numbers, 44)); 
console.log(indexFind(numbers, 56)); 
