# Day 12 - Conditions

## What I Learned

Today I practiced JavaScript conditions using:

- `if`
- `else if`
- `else`

Conditions allow a program to make decisions based on whether a condition is true or false.

## Project: Student Grade Classification Tool

I created a Student Grade Classification Tool that accepts a student's grade and displays the corresponding classification.

The classification rules used in this project are:

- 90 and above: Excellent
- 80 and above: Very Good
- 70 and above: Good
- 60 and above: Pass
- Below 60: Fail


## How It Works

1. The user enters a student's grade.
2. JavaScript reads the entered value and converts it to a number.
3. The program checks the grade using `if`, `else if`, and `else`.
4. The corresponding classification is displayed on the page.

## Testing

## Testing

Test Case 1:
- Input: 95
- Expected Result: Excellent
- Actual Result: Excellent
- Status: Passed

Test Case 2:
- Input: 75
- Expected Result: Good
- Actual Result: Good
- Status: Passed

Test Case 3:
- Input: 50
- Expected Result: Fail
- Actual Result: Fail
- Status: Passed

## Result

The Student Grade Classification Tool worked successfully.

The program correctly classified the entered grades:
- 95 as Excellent.
- 75 as Good.
- 55 as Fail.

All tested cases produced the expected results.