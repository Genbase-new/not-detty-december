const name = "basit";
let result = "";

for (let index = 0; index < name.length; index++) {
  if (index % 2 === 0) {
    result += name[index];
  }
}

console.log(result);

