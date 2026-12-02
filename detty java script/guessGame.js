const prompt = require("prompt-sync")();




let gameGuess=0;
let secretCode=21;
let count=0;
while(gameGuess!=secretCode){

	let gameGuess = Number(prompt("Enter Number of guess: "));
     	
     	if(gameGuess==secretCode){
     	
     	console.log("Yay, you got it right");
     	    break;
     	}
     	else if(gameGuess>secretCode){
     	
     	console.log("Opps,you had an higher guess");
     	}
     	else{
     	
     	console.log("Opps,you had an lower guess");
     	}
     	}
