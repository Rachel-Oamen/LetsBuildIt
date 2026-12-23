//write a program that outputs all even numbers from 0 to 12.

/*let number = 0;
while(number <=12){
console.log(number);
number+=2;
}*/

//Using the while loop
const prompt = require("prompt-sync")();

let number = Number(prompt("Kindly eneter a number: "));
counter = 0;
while(counter <= number){
console.log(counter);
counter+=2;
}
