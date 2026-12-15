# Day 17 – Forms and Validation

## 1. What I Learned
- How to validate form input using JavaScript.
- How to prevent a form from submitting with invalid data.
- How to use the `trim()` method to remove extra spaces.
- How to display useful error and success messages.
- How to validate minimum and maximum input length.

## 2. What I Built
I improved my JavaScript To-Do List application by adding input validation.

The application now:
- Rejects empty task input.
- Requires tasks to contain at least 3 characters.
- Limits tasks to 50 characters.
- Displays useful error messages.
- Displays success messages when tasks are added, edited, or deleted.
- Validates task input when adding or editing tasks.

## 3. JavaScript Concepts Used
- `addEventListener()`
- `preventDefault()`
- `trim()`
- `if` statements
- Functions
- `return`
- `textContent`
- Form validation

## 4. Testing

**Test Case 1 – Empty Input**
- Action: Clicked Add Task without entering any text.
- Expected Result: An error message should appear.
- Actual Result: "Please enter a task."
- Status: Passed.

**Test Case 2 – Short Input**
- Action: Entered "Hi" and clicked Add Task.
- Expected Result: The application should reject the input.
- Actual Result: "Task must contain at least 3 characters."
- Status: Passed.

**Test Case 3 – Valid Task**
- Action: Entered "Study JavaScript" and clicked Add Task.
- Expected Result: The task should be added successfully.
- Actual Result: The task appeared in the list with a success message.
- Status: Passed.

**Test Case 4 – Invalid Edit**
- Action: Tried to edit a task using "Hi".
- Expected Result: The application should reject the updated task.
- Actual Result: An error message appeared.
- Status: Passed.

**Test Case 5 – Delete Task**
- Action: Clicked Delete and confirmed the deletion.
- Expected Result: The task should be removed.
- Actual Result: The task was deleted successfully.
- Status: Passed.

## 6. What I Practiced
I practiced JavaScript form validation and learned how to provide useful feedback to users when they enter invalid data.