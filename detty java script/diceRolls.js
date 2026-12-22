function diceRandoms(){
	return Math.floor(Math.random()*6)+1;
	}
	
function diceRolls(rolls){
	let frequency = new Array(13);
	frequency=[0,0,0,0,0,0,0,0,0,0,0,0,0];
	for(let index=0; index< rolls; index++){
		frequency[diceRandoms() + diceRandoms()]++
		}
		return frequency;
		}
function table(frequency){
	for(let sum=2; sum<frequency.length; sum++){
	console.log(sum,frequency[sum]);
	}
	}
	
table(diceRolls(36_000_000));

