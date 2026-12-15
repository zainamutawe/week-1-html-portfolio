# Day 18 – Local Storage and JSON

## 1. What I Learned
- How to store data in the browser using Local Storage.
- How to retrieve saved data from Local Storage.
- How to convert JavaScript data into JSON using `JSON.stringify()`.
- How to convert JSON data back into JavaScript using `JSON.parse()`.
- How to keep tasks saved after refreshing the page.

## 2. What I Built
I improved my JavaScript To-Do List application by adding Local Storage.

The application now:
- Saves tasks in the browser.
- Loads saved tasks when the page opens.
- Keeps tasks after refreshing the page.
- Saves changes when tasks are edited.
- Removes saved tasks when they are deleted.

## 4. Testing

**Test Case 1 – Add and Save a Task**
- Action: Added "Study JavaScript" and refreshed the page.
- Expected Result: The task should remain visible.
- Actual Result: The task remained visible after refreshing.
- Status: Passed.

**Test Case 2 – Edit and Save a Task**
- Action: Changed "Study JavaScript" to "Practice JavaScript" and refreshed the page.
- Expected Result: The updated task should remain visible.
- Actual Result: The updated task remained visible.
- Status: Passed.

**Test Case 3 – Delete and Save Changes**
- Action: Deleted the task and refreshed the page.
- Expected Result: The deleted task should not reappear.
- Actual Result: The task remained deleted after refreshing.
- Status: Passed.

## 6. What I Practiced
I practiced using Local Storage and JSON to make my To-Do List application preserve data across page refreshes.