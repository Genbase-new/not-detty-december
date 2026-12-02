const prompt= require('prompt-sync')();
let packages=prompt("How many packages did you deliver: ");
let answer=pizzaDeliveries(packages);
console.log(answer);


function pizzaDeliveries(packages){

  let initialPay = 5000;
  let finalPay = 0;

  if (packages < 0 || packages > 100) {
    console.log("You entered the wrong result");
  } else if (packages >= 70) {
    finalPay = packages * 500 + initialPay;
  } else if (packages >= 60 && packages <= 69) {
    finalPay = packages * 250 + initialPay;
  } else if (packages >= 50 && packages <= 59) {
    finalPay = packages * 200 + initialPay;
  } else {
    finalPay = packages * 160 + initialPay;
  }

  return ("Your Final pay for delivering " + packages + " packages is " + finalPay);
  }


