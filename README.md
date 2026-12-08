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

**Primary Actor:** Student  
**Precondition:** The student has opened the Study Mode screen and does not have an active study session.  
**Trigger:** The student selects a study duration.

**Main Success Scenario:**

1. Student selects a study duration from the available options (15, 25, 30, 50 or 60 minutes).
2. System validates the selected duration.
3. System updates the selected study duration.
4. System displays the corresponding study time and potential coin reward.

**Extensions:**

- 2a. The selected duration is invalid → system reports an error → return to step 1.

**Success Outcome:** The selected study duration is updated and the student can start a study session.

### Use Case 5: Start Study Session

**Primary Actor:** Student  
**Precondition:** The student is logged in, has opened the Study Mode screen, has selected a valid study duration, and does not have an active study session.  
**Trigger:** The student clicks the Start Session button.

**Main Success Scenario:**

1. Student clicks the Start Session button.
2. System validates the student's username, selected duration and absence of an existing active study session.
3. System creates a new study session with the selected duration and records the start time.
4. System stores the study session and marks it as active.
5. System starts the countdown timer and displays the remaining study time.
6. System disables duration selection and dashboard navigation and replaces the Start Session button with the Quit Session button.

**Extensions:**

- 2a. No username is provided → system reports that the student must be logged in → use case ends.
- 2b. The selected duration is invalid → system reports an error → return to duration selection.
- 2c. The student already has an active study session → system reports an error → the existing session remains unchanged.

**Success Outcome:** A study session is active and the countdown timer is running.

### Use Case 6: Complete Study Session

**Primary Actor:** Student  
**Precondition:** The student has an active study session.  
**Trigger:** The selected study duration elapses.

**Main Success Scenario:**

1. Student studies for the selected duration.
2. System verifies that the student has an active study session and that the required duration has elapsed.
3. System marks the study session as completed.
4. System calculates the coins earned (1 coin for every 5 minutes of the completed study session).
5. System adds the earned coins to the student's character.
6. System displays a completion message and the number of coins earned.
7. System returns the interface to its inactive state, enabling duration selection and dashboard navigation.

**Extensions:**

- 2a. No valid username is provided → system reports an error → use case ends.
- 2b. No active study session exists → system reports an error → no coins are awarded.
- 2c. The required study duration has not elapsed → the study session remains active and no coins are awarded.
- 2d. The study session has already been completed or terminated → no additional coins are awarded.

**Success Outcome:** The study session is marked as completed and the student receives the corresponding coin reward.

### Use Case 7: Quit Study Session

**Primary Actor:** Student  
**Precondition:** The student has an active study session.  
**Trigger:** The student clicks the Quit Session button.

**Main Success Scenario:**

1. Student clicks the Quit Session button.
2. System displays a confirmation message informing the student that no coins will be awarded.
3. Student confirms the decision to quit.
4. System verifies that the study session is active and has not already reached its completion time.
5. System marks the study session as quit.
6. System stops the countdown timer.
7. System returns the interface to its inactive state without awarding any coins.

**Extensions:**

- 3a. Student cancels the confirmation → the study session continues.
- 4a. No valid username is provided → system reports an error → use case ends.
- 4b. No active study session exists → system reports an error → use case ends.
- 4c. The study duration elapses while the confirmation is displayed → the session is completed instead of being quit.

**Success Outcome:** The study session is terminated and no coins are awarded for quitting.

### Use Case 8: Play Study Music

**Primary Actor:** Student  
**Secondary Actor:** Spotify  
**Precondition:** The student has opened the Study Mode screen and connected their Spotify account.  
**Trigger:** The student clicks the Play Music button.

**Main Success Scenario:**

1. Student clicks the Play Music button.
2. System verifies that the student is logged in and has connected their Spotify account.
3. System requests playback of the predefined study playlist through Spotify.
4. Spotify begins playing the study playlist.
5. System updates the music playback status and enables the Stop Music button.

**Extensions:**

- 2a. No valid username is provided → system reports an error → use case ends.
- 2b. Spotify is not connected → system prevents playback and directs the student to connect Spotify through their profile.
- 3a. Spotify playback fails due to account restrictions, unavailable playback devices, authentication issues or network errors → system reports an error.

**Success Outcome:** The study playlist plays through the student's connected Spotify account.

### Use Case 9: Stop Study Music

**Primary Actor:** Student  
**Secondary Actor:** Spotify  
**Precondition:** The student has connected their Spotify account and study music is playing.  
**Trigger:** The student clicks the Stop Music button.

**Main Success Scenario:**

1. Student clicks the Stop Music button.
2. System verifies that the student is logged in and has connected their Spotify account.
3. System sends a request to pause Spotify playback.
4. Spotify pauses the study playlist.
5. System updates the music playback status and enables the Play Music button.

**Extensions:**

- 2a. No valid username is provided → system reports an error → use case ends.
- 2b. Spotify is not connected → system prevents the playback request.
- 3a. Spotify fails to pause playback → system reports an error.

**Success Outcome:** Study music is paused without interrupting the student's study session or countdown.

### Use Case 10: Equip Avatar

**Primary Actor:** Student
**Precondition:** The student is logged in and currently in the shop view with one avatar already equipped. 
**Trigger:** The student clicks the equip button on an avatar they own.

**Main Success Scenario:**

1. The user selects a new avatar.
2. The user equips the new avatar.
3. The system checks if the user is able to equip that avatar.
4. The system records the change in avatars.
5. The system shows the user their new current avatar.

**Extensions:**

- 2a. The user has not unlocked the avatar yet → system reports an error → use case ends.
- 2b. The system cannot record the selection → system reports an error → use case ends.

**Success Outcome:** The user is able to equip any of their purchased avatars and record that change.

### Use Case 11: Purchase Avatar

**Primary Actor:** Student
**Precondition:** The student is logged in and currently in the shop view viewing their unpurchased avatars and has enough coins to purchase a new one.
**Trigger:** The student clicks the purchase button on an avatar they don't own.

**Main Success Scenario:**

1. The user selects an unpurchased avatar. 
2. The user buys the unpurchased avatar. 
3. The system checks if the user is able to afford the avatar. 
4. The system records the purchase. 
5. The system shows the purchased avatar is an available avatar to equip (now own purchased avatar - Use Case 11).


**Extensions:**

- 2a. The user cannot afford the avatar → system reports insufficient funds → use case ends.
- 2b. The system cannot record the selection → system reports an error → use case ends.

**Success Outcome:** The avatar addition is recorded and the price of the avatar is deducted from coin balance.

### Use Case 12: Track Coin Balance on Home Page
**Primary Actor:** Student
**Precondition:** The student has logged into their account, and is on the Home Page.
**Trigger:** The student wants to immediately see their coin balance to determine if they can go to the Shop to purchase
any avatars.

**Main Success Scenario:** 

1. The student has either increased their coin balance by completing a study session or task or decreased it by 
purchasing an avatar previously. 
2. The student wants to see their current coin balance when navigating back to the home page.
3. After verifying their coin balance, the student can have clarity whether they may want to proceed with buying an item 
from the shop.

**Success Outcome:** The student is able to view their coin balance as soon as their balance increases or decreases.

### Use Case 13: Affirmation Space For Positivity
**Primary Actor:** Student
**Secondary Actor:** Affirmation Generator API
**Precondition:** Student has navigated to the home page.
**Trigger:** Student has clicked the Affirmation Space button.

**Main Success Scenario:** 
1. The student clicks on the Affirmation Space, which brings them to a new window where they see a screen saying
"Press the button for an affirmation!"
2. The student clicks the "Generate Affirmation" button.
3. The student sees an affirmation generated on the screen.

**Extensions:**
3a. The student does not see an affirmation generated → system reports an error likely due to poor internet connection
→ student reruns program → sees affirmation

**Success Outcome:** The student is able to view an affirmation and self-esteem is boosted.

### Use Case 14: Get Multiple Affirmations
**Primary Actor: Student**
**Secondary Actor: Affirmation Generator API**
**Precondition:** The student is in the Affirmation Space and has generated an affirmation. 
**Trigger:** The student clicks the "generate affirmation" more than once.

**Main Success Scenario:**
1. The student has navigated to the Affirmation Space page, and has already generated an affirmation.
2. The student wants more than one affirmation, and clicks "generate affirmation" again
3. Student is able to see a new random affirmation after every time they click the button.

**Success Outcome:** The student is able to get more than one randomly generated affirmation and their positivity and 
self-esteem is boosted.

### Use Case 15: Create Account (Sign Up)

**Primary Actor:** Student  
**Precondition:** The student does not have an existing StudyQuest account.  
**Trigger:** The student clicks the Sign Up button.

**Main Success Scenario:**

1. Student clicks the Sign Up button.
2. System displays a registration form requesting a username and password.
3. Student enters the required information.
4. System validates the username and password.
5. System verifies that the username is unique.
6. System creates and saves the new account with a hashed password.
7. System displays the successful account creation.

**Extensions:**

- 4a. The username or password does not meet the requirements → the system displays an error message and allows the student to try again.
- 5a. The username already exists → the system rejects the registration and asks the student to choose another username.

**Success Outcome:** A new StudyQuest account is successfully created and saved.


### Use Case 16: Log In

**Primary Actor:** Student  
**Precondition:** The student has an existing StudyQuest account.  
**Trigger:** The student clicks the Log In button.

**Main Success Scenario:**

1. Student clicks the Log In button.
2. System displays the username and password fields.
3. Student enters their credentials.
4. System verifies the username and password against the existing account.
5. System loads the student's saved account data, including tasks, coins, and character customization.
6. System redirects the student to the main dashboard.

**Extensions:**

- 4a. The username does not exist or the password is incorrect → the system displays an error message and allows the student to try again.

**Success Outcome:** The student successfully logs into their account and can continue their saved progress.


### Use Case 17: View Account

**Primary Actor:** Student  
**Precondition:** The student is logged into their StudyQuest account.  
**Trigger:** The student opens the Profile Page.

**Main Success Scenario:**

1. Student opens the Profile Page.
2. System retrieves the current student's account information.
3. System displays the student's account information and current character.
4. System displays the student's Spotify connection status.
5. Student can return to the main dashboard.

**Success Outcome:** The student can successfully view their account information, character, and Spotify connection status.


### Use Case 18: Connect Spotify

**Primary Actor:** Student  
**Precondition:** The student is logged into StudyQuest and has not connected a Spotify account.  
**Trigger:** The student clicks the Connect Spotify button on the Profile Page.

**Main Success Scenario:**

1. Student opens the Profile Page.
2. Student clicks the Connect Spotify button.
3. System redirects the student to Spotify's authorization page.
4. Student grants permission to connect their Spotify account.
5. System completes the authorization process and associates the Spotify connection with the student's StudyQuest account.
6. System updates the Profile Page to display Spotify Connected.
7. Student can access the supported Spotify music playback features during study sessions.

**Extensions:**

- 4a. The student cancels or denies authorization → the Spotify account remains disconnected.
- 5a. The connection cannot be completed → the system allows the student to retry.
- 1a. The student has already connected a Spotify account → the system displays Spotify Connected instead of the Connect Spotify button.

**Success Outcome:** The student's Spotify account is successfully connected to StudyQuest, enabling supported music playback during study sessions.
---

## Minimal Viable Product (MVP)

| Team Member | MVP Use Case       |
|-------------|--------------------|
| Keerthi     | # 1, 2, 3          |
| Vishwa      | # 10, 11           |
| Arwa        | # 4, 5, 6, 7, 8, 9 |
| Sarah       | # 12, 13, 14       |
| Esther      | # 15, 16, 17, 18   |

---

## Entities

### Entity 1: Task

Represents an individual task created by a student. It encapsulates the task's title, due date, priority, note and completion status.

**Attributes**

- `id`: The unique identifier of the task.
- `title`: The title of the task.
- `dueDate`: The date by which the task is due.
- `priority`: The priority level of the task (1 = Low, 2 = Mid, 3 = High).
- `note`: An optional note describing the task.
- `completed`: Whether the task has been completed.

**Methods**

- `getId()`: Returns the task's unique identifier.
- `getTitle()`: Returns the task's title.
- `getDueDate()`: Returns the task's due date.
- `getPriority()`: Returns the task's priority level.
- `getNote()`: Returns the task's note.
- `isCompleted()`: Determines whether the task has been completed.
- `markComplete()`: Marks the task as completed.
- `isOverdue(today)`: Determines whether the task is overdue relative to the given date.

**Business Rules**

- A task must have a title that is not blank.
- A task must have a due date.
- Priority must be 1, 2 or 3.
- A task starts out incomplete.
- A task with no note is given an empty note.
- A task is overdue only if it is not completed and its due date is before today.

- 
 ### Entity 2: StudySession

Represents an individual timed study session initiated by a student. It encapsulates the session's duration, progress, completion status and reward calculation.

**Attributes**

- `plannedMinutes`: The selected duration of the study session.
- `minutesCompleted`: The number of study minutes completed.
- `status`: The current status of the session (In Progress, Completed or Quit).
- `startTime`: The time at which the study session began.

**Methods**

- `getPlannedMinutes()`: Returns the planned study duration.
- `getRemainingSeconds()`: Calculates the remaining study time.
- `getStartTime()`: Returns the session's start time.
- `isFinished()`: Determines whether the required duration has elapsed.
- `complete()`: Marks an eligible study session as completed.
- `quit()`: Terminates an active study session.
- `earnCoin()`: Calculates the coin reward for a completed study session.

**Business Rules**

- Only completed study sessions earn coins.
- Students earn one coin for every five minutes of a completed session.
- Quitting a study session does not award coins.
- A student cannot start another study session while one is already active. 
**Methods**

- `calculateCoins()`
- `checkPriority()`

### Entity 3: User

Represents a registered StudyQuest user. It encapsulates the user's account credentials, study character, and personal tasks.

**Attributes**

- `username` (`String`): The unique username of the user.
- `passwordHash` (`String`): The hashed password used for authentication.
- `character` (`StudyCharacter`): The study character associated with the user.
- `tasks` (`List<Task>`): The collection of tasks belonging to the user.

**Methods**

- `getUsername()`: Returns the user's username.
- `getPasswordHash()`: Returns the stored password hash for data persistence.
- `verifyPassword(String inputPassword)`: Verifies whether the provided password matches the stored password hash.
- `getCharacter()`: Returns the user's study character.
- `getTasks()`: Returns the user's task collection.
- `addTask(Task task)`: Adds a new task to the user's task collection.
- `fromStoredHash(String username, String passwordHash, StudyCharacter character, List<Task> tasks)`: Reconstructs a user from previously saved account data without hashing the stored password hash again.

**Business Rules**

- Each user must have a unique username.
- Passwords are stored as hashes rather than plain text.
- The provided password must match the stored password hash for successful authentication.
- Each user has their own study character and task collection.
- User data and progress are preserved across application sessions through JSON storage.

### Entity 4: StudyCharacter

Represents the user's virtual study character. It encapsulates the character's coin balance and wardrobe, supporting the reward system and avatar customization features.

**Attributes**

- `coins` (`int`): The current coin balance of the character.
- `wardrobe` (`Wardrobe`): The wardrobe associated with the character, containing avatar customization information.

**Methods**

- `getCoins()`: Returns the character's current coin balance.
- `getWardrobe()`: Returns the character's wardrobe.
- `addCoins(int amount)`: Adds the specified number of coins to the character's balance.
- `spendCoins(int amount)`: Deducts the specified number of coins if the character has sufficient balance and returns whether the transaction is successful.
- `canAfford(int price)`: Determines whether the character has enough coins to afford an item.

**Business Rules**

- Completing eligible tasks and study sessions earns coins.
- Coins can be spent on avatar customization items.
- A character must have sufficient coins to complete a purchase.
- Unsuccessful purchases do not deduct coins.
- The character's coin balance and wardrobe information are preserved across application sessions.


### Entity 5: Wardrobe

Entity to manage the user's avatars and help handle the equip avatar and purchase avatar use cases.

**Attributes**

- `currentAvatar`: The avatar that is currently equipped.
- `purchasedAvatars`: The avatars that the user owns and is able to equip.
- `unpurchasedAvatars`: The avatars the user doesn't own and can't equip.

**Methods**
- `equipAvatar()`: Switches the currentAvatar value to the avatar being passed in.
- `getCurrentAvatar()`: Returns the avatar currently equipped.
- `getPurchasedAvatars()`: Returns the list of owned/purchased avatars.
- `getUnpurchasedAvatars()`: Returns the list of avatars the user has yet to purchase.
- `purchaseAvatar()`: Moves an avatar from the unpurchasedAvatars to purchasedAvatars.
- `getPurchasedAvatar()`: Returns the Avatar by searching its name in the purchasedAvatars.
- `getUnpurchasedAvatar()`: Returns the Avatar by searching its name in the unpurchasedAvatars.

### Entity 6: Avatar

Represents an avatar in the Shop.

**Attributes**

- `avatarName`: The name of the avatar.
- `imgPath`: The path to find the image of the avatar in files.
- `price`: The price to buy the avatar.

**Methods**
- `getAvatarName()`: Returns the name of the avatar.
- `getImgPath()`: Returns the path to find the avatar's image.
- `getPrice()`: Returns the price of the avatar.
---

## API Usage

### Spotify Web API

**API Name:** Spotify Web API

**Documentation:** [Spotify Web API Documentation](https://developer.spotify.com/documentation/web-api)

**How it is used in the program:**

StudyQuest integrates the Spotify Web API to allow students to listen to a predefined study playlist while completing study sessions. Students can connect their Spotify accounts through their profile and control music playback directly from the Study Mode screen.

The application uses OAuth 2.0 with Proof Key for Code Exchange (PKCE) to authorize access to the student's Spotify account. Access tokens are refreshed when necessary.

**API Endpoints**

| Method | Endpoint | Purpose |
|---|---|---|
| PUT | `/v1/me/player/play` | Start playback of the study playlist |
| PUT | `/v1/me/player/pause` | Pause music playback |
| POST | `/api/token` | Obtain or refresh access tokens |

**Authorization Scopes**

- `user-read-playback-state`
- `user-modify-playback-state`

**Limitations**

- An internet connection is required.
- Spotify playback control requires an eligible Spotify Premium account and an available playback device.
- Spotify application access restrictions may apply.
- Music playback is independent of the study countdown.
- Students must connect their Spotify account before accessing music controls.

The Spotify integration follows Clean Architecture by separating API communication from the business logic of the Play Study Music and Stop Study Music use cases.

---

### Random Affirmation Generator API

**API Name:** Affirmations API (affirmations.dev)

**Documentation:** [Affirmations API Documentation](https://www.affirmations.dev/)

**How it is used in the program:**
The Affirmations API is used in the Affirmation Space, which is a part of StudyQuest a student can navigate to on the
right side of the Home Page. When a student clicks "Generate Affirmation," the application requests a new affirmation 
and displays it on screen.
The API is free and does not require an account, API key, or authorization.

**API Endpoints**

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `https://www.affirmations.dev/` | Retrieve one random affirmation |

**Example Response**

```json
{"affirmation": "I know you'll sort it out"}
```

**Limitations**
- Internet connection required
- Pool of affirmations is finite, so eventually student may receive the same affirmation.

The Affirmation Space follows Clean Architecture by separating 
API communication (`AffirmationDataAccessObject`) from the business logic of the Affirmation Space For Positivity
and Get Multiple Affirmations use cases.

---

## Design Diagrams

### UML Class Diagram


### Sequence Diagrams

---

## How to Run

**Requirements:** Java 11 or newer, and Maven.

1. Clone the repo and open it in IntelliJ as a Maven project.
2. Open `src/main/java/app/Main.java` and run it.
3. A application will pop up where you can interact with our program by first logging in/signing up for an account.

**Run the tests:** In IntelliJ, right-click the `src/test/java` folder and choose **Run 'Tests in 'java''**.

**Check code style:** Follow the [CSC207 course notes](https://github.com/CSC207-UofT/207-course-notes/blob/main/code-style-and-documentation.md) to set up the CSC207 Checks, then run them on the whole project.


---

## Notes

### Data Persistence — JSON Storage

StudyQuest uses local JSON storage to preserve user data across application sessions. The `FileUserDAO` class uses Google Gson to serialize and deserialize user data.

The following information is stored:

- User account information
- Hashed passwords
- User tasks and their completion status
- Earned coins
- Character customization and wardrobe information

When a user creates an account or updates their progress, the corresponding data is saved to the local JSON file. When the user logs in again, the system reconstructs the saved user data, allowing the user to continue their previous progress.

For security purposes, passwords are stored as hashes rather than plain text. Temporary file replacement is also used to reduce the risk of data corruption during saving.

The JSON storage implementation is located in the Data Access layer, following the principles of Clean Architecture and maintaining separation between business logic and data persistence.
