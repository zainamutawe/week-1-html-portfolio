### Day 23 – Number Guessing Game

What I Learned :

* Used Random to generate a random number between 1 and 100.
* Used Scanner to read the user’s guesses from the console.
* Used a while loop to repeat the guessing process until the correct number is entered.
* Used if and else if statements to check whether the guess is too low or too high.
* Used comparison operators (!=, <, >) to compare the user’s guess with the secret number.
* Displayed messages to guide the user until the correct number was guessed.

Program Output :

Welcome to the Number Guessing Game!
I have chosen a number between 1 and 100.
Try to guess the number.
Enter your guess: 50
Too low! Try again.
Enter your guess: 100
Too high! Try again.
Enter your guess: 75
Too low! Try again.
Enter your guess: 87
Too high! Try again.
Enter your guess: 81
Too low! Try again.
Enter your guess: 84
Congratulations! You guessed the correct number!
Process finished with exit code 0

Testing :

* Test 1: Entered 50, and the program displayed “Too low! Try again.”
* Test 2: Entered 100, and the program displayed “Too high! Try again.”
* Test 3: Entered 84, and the program displayed the correct guessing message.
* Result: Process finished with exit code 0.