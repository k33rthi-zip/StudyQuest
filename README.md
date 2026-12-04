# StudyQuest

## Team Information

### Team Members

- Keerthi
- Arwa
- Esther
- Vishwa
- Sarah

---

## Project Description

### Domain: Productivity

StudyQuest is a student productivity website with a cozy game where students organize their courses, assignments, deadlines, and daily tasks, and use a built-in study timer to track focus on work. Productivity becomes gamified: completing tasks and study sessions earns coins, which the student uses to level up their character, keep streaks, and customize a virtual room with a pet.

### Problem

Students often struggle with motivation, procrastination, and consistent study habits. Traditional productivity apps help organize responsibilities but don't make completing them rewarding. StudyQuest adds rewards for completing academic work, which makes it fulfilling.

---

## User Stories

1. As a student taking several courses, I want to organize my assignments by course so that I can see what work belongs to each class.
2. As a student with many upcoming deadlines, I want to record when each assignment is due and how important it is so that I know what to work on first.
3. As a student who struggles with motivation, I want to be rewarded when I finish a task so that completing my work feels satisfying.

---

## Use Cases

### Use Case 1: Add Task

**Primary Actor:** Student
**Precondition:** The student has opened the Task Manager screen.
**Trigger:** The student clicks the Add Task button.

**Main Success Scenario:**

1. Student provides a title, due date (YYYY-MM-DD), priority (Low, Mid or High), and an optional note, then clicks Add Task.
2. System validates the information.
3. System saves the task.
4. System presents the task in the Task List, ordered by due date and then priority (highest first), clears the form, and shows "Task added."

**Extensions:**

- 2a. Title is empty → system reports the missing title → return to step 1.
- 2b. Due date is not a valid YYYY-MM-DD date → system reports the error → return to step 1.
- 2c. Due date is in the past → the system asks the student to confirm → if confirmed, continue at step 3; otherwise the task is not added and the use case returns to step 1.

**Success Outcome:** The task is stored and shown in the Task List.

### Use Case 2: Complete Task

**Primary Actor:** Student
**Precondition:** The student has opened the Task Manager screen and the Task List has at least one incomplete task.
**Trigger:** The student selects a task in the Task List and clicks the Complete Task button.

**Main Success Scenario:**

1. Student selects a task in the Task List and clicks Complete Task.
2. System checks that the task exists and is not already complete.
3. System marks the task as complete.
4. System calculates the coins earned from the task's priority and how many days before the due date it was completed (5 coins per priority level, plus the task's priority in coins for each full day early, counting at most 7 days).
5. System adds the coins to the student's character.
6. System removes the task from the Task List (which still shows the remaining tasks ordered by due date, then priority) and shows the reward in the status bar, for example "Task completed! +27 coins (4 days early). Total: 27 coins."

**Extensions:**

- 1a. No task is selected → system shows "Select a task in the Task List first." → return to step 1.
- 2a. The task no longer exists → system reports "That task no longer exists." → use case ends.
- 2b. The task is already complete → system reports "That task is already complete." → use case ends and no coins are awarded.
- 4a. The task is completed on its due date → system awards the base reward only (5 coins × priority) and shows "on time" → continue at step 5.
- 4b. The task is overdue → system awards half the base reward (minimum 1 coin) and shows "late, reduced reward" → continue at step 5.

### Use Case 3: Sort Tasks

**Primary Actor:** Student
**Precondition:** The student has opened the Task Manager screen.
**Trigger:** The student chooses a sort option from the Sort By control above the Task List.

**Main Success Scenario:**

1. Student chooses a sort option (Due Date or Priority).
2. System retrieves the incomplete tasks.
3. System orders them: by Priority puts High first, then Mid, then Low, with the earliest due date first within each level. By Due Date puts the earliest due date first and ignores priority.
4. System presents the reordered Task List and shows the active sort in the status bar, for example "Sorted by Priority."

**Extensions:**

- 2a. There are no tasks → system shows the empty Task List and the "Create your first task!" hint → use case ends.

**Success Outcome:** The task list shows the same tasks in the order the student chose.
### Use Case 4: Select Study Duration

**Primary Actor:** Student **Precondition:** The student has opened the Study Mode screen. **Trigger:** The student selects a study duration.

**Main Success Scenario:**

1. Student selects a study duration from the available options (15, 25, 30, 50 or 60 minutes).
2. System validates the selected duration.
3. System updates the selected study duration.
4. System displays the selected duration on the Study Mode screen.

**Extensions:**

- 2a. The selected duration is invalid → system reports an error → return to step 1.

**Success Outcome:** The selected study duration is stored and the student can start a study session.

### Use Case 5: Start Study Session

**Primary Actor:** Student **Precondition:** The student has opened the Study Mode screen and selected a valid study duration. **Trigger:** The student clicks the Start button.

**Main Success Scenario:**

1. Student clicks the Start button.
2. System retrieves and validates the selected study duration.
3. System creates a new study session with the selected duration and records the start time.
4. System marks the study session as active.
5. System starts the countdown timer and displays the remaining study time.

**Extensions:**

- 2a. The selected duration is invalid → system reports an error → return to the duration selection screen.

**Success Outcome:** A study session is active and the countdown timer is running.

### Use Case 6: Complete Study Session

**Primary Actor:** Student **Precondition:** The student has an active study session. **Trigger:** The student completes the selected study duration.

**Main Success Scenario:**

1. Student studies for the selected duration.
2. System verifies that the required study duration has elapsed.
3. System marks the study session as completed.
4. System calculates the coins earned (1 coin for every 5 minutes of the completed study session).
5. System adds the earned coins to the student's character.
6. System displays the successful completion of the study session and the number of coins earned.

**Extensions:**

- 2a. The required study duration has not elapsed → the study session remains active and no coins are awarded.

**Success Outcome:** The study session is marked as completed and the student receives the corresponding coin reward.

### Use Case 7: Quit Study Session

**Primary Actor:** Student **Precondition:** The student has an active study session. **Trigger:** The student clicks the Quit button.

**Main Success Scenario:**

1. Student clicks the Quit button.
2. System terminates the active study session.
3. System marks the study session as quit.
4. System stops the countdown timer.
5. System returns the student to the study duration selection screen without awarding any coins.

**Success Outcome:** The study session is terminated and no coins are awarded.

---

## Minimal Viable Product (MVP)

| Team Member | MVP Use Case |
|-------------|--------------|
| Keerthi     | 1, 2, 3      |
| Vishwa      | #      |
| Member      | #     |
| Member      | #     |
| Member      | #      |

---

## Entities

### Entity 1: 

**Attributes**

- Coins

### Entity 2: Task

**Attributes**

- Priority level
- Date
- Boolean Completed

**Methods**

- `calculateCoins()`
- `checkPriority()`

---

## API Usage

**API Name:**
**Documentation:** [Link]
**How it is used in the program:**

---

## Design Diagrams

### UML Class Diagram

### Sequence Diagrams

---

## How to Run

TO DO [Instructions for running the program.]

---

## Notes

[Any additional notes]
