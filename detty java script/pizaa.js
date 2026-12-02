const prompt = require('prompt-sync')();
let guestNumbers = prompt("Enter the guest number: ")
let sapaSize = 4;
let smallMoney = 6;
let bigBoys = 8;
let odogwu = 12;

let leftOvers = 0;
let boxNumbers = 0;
let price = 0;


console.log(
    "--Enter Pizza Types--" +
    "\n1. Sapa Size" +
    "\n2. Small Money" +
    "\n3. Big Boys" +
    "\n4. Odogwu"
);

let pizzaMenuOption = Number(prompt("Enter your Choice: "));

switch (pizzaMenuOption) {
  case 1:
    if (guestNumbers % sapaSize === 0) {
      boxNumbers = guestNumbers / sapaSize;
    } else {
      boxNumbers = Math.floor(guestNumbers / sapaSize) + 1;
    }
    leftOvers = boxNumbers * sapaSize - guestNumbers;
    price = boxNumbers * 2500;
    break;
  case 2:
    if (guestNumbers % smallMoney === 0) {
      boxNumbers = guestNumbers / smallMoney;
    } else {
      boxNumbers = Math.floor(guestNumbers / smallMoney) + 1;
    }
    leftOvers = boxNumbers * smallMoney - guestNumbers;
    price = boxNumbers * 2900;
    break;
  case 3:
    if (guestNumbers % bigBoys === 0) {
      boxNumbers = guestNumbers / bigBoys;
    } else {
      boxNumbers = Math.floor(guestNumbers / bigBoys) + 1;
    }
    leftOvers = boxNumbers * bigBoys - guestNumbers;
    price = boxNumbers * 4000;
    break;
  case 4:
    if (guestNumbers % odogwu === 0) {
      boxNumbers = guestNumbers / odogwu;
    } else {
      boxNumbers = Math.floor(guestNumbers / odogwu) + 1;
    }
    leftOvers = boxNumbers * odogwu - guestNumbers;
    price = boxNumbers * 5200;
    break;
  default:
    console.log("Invalid input");
}

console.log("The Number of boxes of pizza to buy " + boxNumbers);
console.log("The left overs " + leftOvers);
console.log("The price is " + price);
