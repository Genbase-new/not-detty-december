
let number=0;
let count=0;
let stars = "";
while(number!=22){
const prompt= require('prompt-sync')();
let number=prompt("Enter favorite number: ");


if(number>1 && number<15){
    count+=1
  for(let rows=0; rows < number; rows++){
      stars += "*";
      }
      stars += "\n";
      }  
   else{
console.log("Enter valid number");
continue;   
}
console.log(stars);
	
}
