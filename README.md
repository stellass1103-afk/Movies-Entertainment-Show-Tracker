# My Personal Project

### Program Proposal

- This application will sort different movies, dramas, tv shows by genre, year released and country of origin.
Users will be able to log the title of the movie as well as providing the above information to keep track of
the shows they have watched or have not. Unwatched shows can be added into watchlist according to user's 
preference. They will also be able to rate the shows that they have watched.

- People who have interest in entertainment program can used this application to keep record of what they want to
watch or rewatch. It can also be used as a database to introduce different movies, dramas, tv shows to other
users. 

- I am interested in this project because I have always wanted to make a list of the show that I have watched.
I think that making an application that I need myself is a way to make use of my programming ability.

### User Stories

- As a user, I want to be able to create an account for the application
- As a user, I want to be able to add shows to my account
- As a user, I want to be able to view all the shows added into my account
- As a user, I want to be able to filter the shows added to my account by genre, year realeased,
  country of origin or watch status
- As a user, I want to be able to rate the shows that I have watched
- As a user, I want to save my show collection in my account after I quit the program
- As a user, I want to be able to reload my show collection in my account without having to create a new one

### Instruction for End User

- You can generate the first required action related to the user story "adding multiple Xs to a Y" by 
log in then select "Add a new show" button
- You can generate the second required action related to the user story "adding multiple Xs to a Y" by
log in the select "View your show collection" button
- You can locate my visual component by the logo on the log in screen and main menu background
- You can save the state of my application by log in and select "Save account data" button
- You can reload the state of my application by log in and select "Load account data" button

### Phase 4: Task 2
- Fri Mar 28 14:53:13 PDT 2025
Added: When The Phone Rings
- Fri Mar 28 14:53:13 PDT 2025
Added: The First Frost
- Fri Mar 28 14:53:13 PDT 2025
Added: City of Romance
- Fri Mar 28 14:53:13 PDT 2025
Added: Melo Movie
- Fri Mar 28 14:53:13 PDT 2025
Added: Study Group
- Fri Mar 28 14:53:13 PDT 2025
Added: Running Man
- Fri Mar 28 14:53:13 PDT 2025
Added: Burried Hearts
- Fri Mar 28 14:53:13 PDT 2025
Data loaded
- Fri Mar 28 14:53:54 PDT 2025
Removed: Running Man
- Fri Mar 28 14:54:05 PDT 2025
Filter applied
- Fri Mar 28 14:54:26 PDT 2025
Removed: Burried Hearts
- Fri Mar 28 14:54:42 PDT 2025
Filter applied
- Fri Mar 28 14:54:45 PDT 2025
Data saved

### Phase 4: Task 3
- If I have more time, I would like to make the genre, year, and country field for my show class to be 
limited to certain values. The current application still only takes in certain strings for those field but
it is depending on options of the JComboBox in the GUI. 
- I would also want to refactor the program to capture the common between normal tabs and the login tab as how
other tabs extend the abstract `Tab` class. Since the log in tab contains the controller, I did not extend it to 
`Tab` class