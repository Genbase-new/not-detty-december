const prompt= require('prompt-sync')();
let petals1=prompt("First lover,Enter numbers of petal: "); 
let petals2=prompt("Second lover,Enter numbers of petal: "); 


const flowerPick=function(numbers,number){

value=false;
if(number%2==0 && numbers%2!=0){
	value=true;
	}
if(number%2!=0 && numbers%2==0){
	value=true;
	}
	return value;
	
}
let result=flowerPick(petals1,petals2)
console.log("Your relationship status is " +result)
