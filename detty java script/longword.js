const wordCount= function(sentence) {
  let longWord = 0;
  let noOfWords = 0;

  for (let index = 0; index < sentence.length; index++) {
    const letter = sentence[index];
    if (letter === " ") {
      if (noOfWords > 5) {
        longWord++;
      }
      noOfWords = 0;
    } else {
      noOfWords++;
    }
  }
  if (noOfWords > 5) {
    longWord++;
  }

  return longWord;
}

console.log(wordCount("I", "will" ,"be" ,"fine" ,"i", "have" ,"to" ,"survive",));

