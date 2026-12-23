/*This program has two statements. The first one asks the user for a number, and show the square of that number.*/

/*const prompt = require("prompt-sync")();

let theNumber = Number(prompt("Enter a number: "));
//let squareOfNumber = theNumber * theNumber;

//let squareOfNumber = Math.pow(theNumber,2);

let squareOfNumber = theNumber**2;
console.log("the square of  the number = " +  squareOfNumber);*/






//using condition statement "if"

/*const prompt = require("prompt-sync")();
let theNumber = Number(prompt("Kindly enter an interger: "));
let squareOfTheNumber = theNumber **2;
    if(!Number.isNaN(theNumber)){
    }
console.log("the square of  the number = " +  squareOfTheNumber);*/



const prompt = require("prompt-sync")();
let theNumber = Number(prompt("Kindly enter an interger: "));
if(!Number.isNaN(theNumber)){
    let squareOfTheNumber = theNumber **2;
console.log("the square of  the number = " +  squareOfTheNumber); 
}
else{
console.log("invalid input, Kindly enter a number");
}
