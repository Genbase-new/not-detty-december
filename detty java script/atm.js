const prompt= require('prompt-sync')();



let balance=1000;
value=true;

while(value){


	console.log(
    "--ATM MENU--" +
    "\n1. Deposit" +
    "\n2. Withdrawal" +
    "\n3. Check Balance" +
    "\n4. Exit"
);
	let atmMenuOption = Number(prompt("Enter your Choice: "));
	 
	 
	 switch(atmMenuOption){
	 case 1:
	let deposit = Number(prompt("Enter your deposit: "));
                    if (deposit > 0) {
                        balance += deposit;
                        console.log("Deposit successful, New balance is " + balance);
                    } else {
                        console.log("Insufficient Funds,deposit");
                    }
                    break;
    case 2:
    let withdrawal = Number(prompt("Enter your Withdrawal: "));
                    if (withdrawal <= 0) {
          console.log("You can't withdraw that amount");
                    } else if (withdrawal > balance) {
          console.log("Insufficient funds,Add money, Balance:" + balance);
                    } else {
                        balance -= withdrawal;
          console.log("Withdrawal successful,New balance:"+balance);
                    }
                    break;
    case 3:
                    console.log("Current balance: #" + balance);
                    break;
    case 4:
                    value = false;
                    console.log("Thank you!,Goodbye!,see you soon");
                    break;
                
        }
	 }






