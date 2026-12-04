const toSentences= function(texts) {
  let counter = 0;
  for (let index = 0; index < texts.length; index++) {
    if (texts[index] === " ") {
      counter++;
    }
  }
  const words = new Array(counter + 1);

  let word = "";
  let indexx = 0;
  for (let count = 0; count < texts.length; count++) {
    const letter = texts[count];
    if (letter === " ") {
      words[indexx] = word;
      indexx++;
      word = "";
    } else {
      word += letter;
    }
  }
  words[indexx] = word;

  return words;
}

console.log(toSentences("I love programming"));
