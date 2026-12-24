//write a program that calculates and shows the value of 2 to the 10th power using loop.

/*     >>> without loop
const number = 2;
let numberInPower10 = number ** 10;
console.log(numberInPower10);*/


//  >>>>> with loop

let result = 1;
let counter = 0;
while(counter <= 10){
    result *= 2;
    counter++;
}
console.log(result);

