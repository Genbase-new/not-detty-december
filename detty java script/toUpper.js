const prompt= require('prompt-sync')();
let word=prompt("Enter favorite word: ");

const toUpperCase=function(text){

let word="";
let letters = [...word]
   for(let index=0; index<text.length; index++){
   let letterValue = text.charCodeAt(index)
	if(letterValue >=97 && letterValue <= 122){
      	let calculate =Math.floor(letterValue-32)
      	word+=String.fromCharCode(calculate)
      	
      	
      	}
      	else {
      	
      	word+=text[index]
      	
      	}
      	    }
      	    return word;
}


console.log(toUpperCase(word))
