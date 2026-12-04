const reverseArrays= function(texts) {
  const reverse = new Array(texts.length);

  for (let index = texts.length - 1; index >= 0; index--) {
    reverse[texts.length - 1 - index] = texts[index];
  }

  return reverse;
}

const name = ["basit", "alao", "oyeyemi"];
console.log(reverseArrays(name));
