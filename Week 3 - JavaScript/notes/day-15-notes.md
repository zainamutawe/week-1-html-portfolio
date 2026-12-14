### Day 15 - DOM and Events

## What I Learned :

* The DOM allows JavaScript to access and update HTML elements.
* Events allow a webpage to respond to user actions, such as button clicks.
* addEventListener() is used to handle events.
* textContent is used to display results and messages on the page.
* Input validation checks user input before performing calculations.
* return stops the function when the input is invalid.

## Project :

Created an interactive grade calculator that accepts a student name and multiple grades, validates the input, and displays the total, average, and grade classification.

## Test Cases :

1. Valid grades - Zaina
    * Grades: 90, 85, 95, 75
    * Expected: Total 345, Average 86.25, Very Good.
    * Result: Passed.
2. Valid grades - Ahmad
    * Grades: 50, 60, 70
    * Expected: Total 180, Average 60, Pass.
    * Result: Passed.
3. Empty student name
    * Expected: Display a validation message.
    * Result: Passed.
4. Empty grades
    * Expected: Display a validation message.
    * Result: Passed.
5. Non-numeric grades
    * Expected: Display a validation message.
    * Result: Passed.
6. Grade above 100
    * Expected: Display a validation message.
    * Result: Passed.

## Summary

Practiced DOM manipulation, event handling, and input validation by building an interactive grade calculator.