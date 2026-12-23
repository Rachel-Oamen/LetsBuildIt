//Collects a number from the user. Calculates its square using **. Calculates its cube using Math.pow().Displays both results.

const prompt = require("prompt-sync")();

    let theNumber = Number(prompt("Kindly enter an integer: "));
    let squareOfTheNumber = theNumber **2;
    let cubeOfTheNumber = Math.pow(theNumber,3);
   
console.log("square of the number= " + squareOfTheNumber); 
console.log("cube of the number= " + cubeOfTheNumber);
