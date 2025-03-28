# Ranked or Rated

## Premise

A role-playing game (RPG) where the user plays as a student who has to manage their time and energy. Throughout the game, the user can choose to invest their time in different areas (such as charisma) to reach different outcomes. The game is to entertain the user and simulate the authentic struggles of a computer science student. 

[You are a struggling college student who attends on a grades-dependent scholarship. As a result, you are often the top of your class and usually work very hard to maintain the grades you have in order to maintain your place in the classroom. However, recently you have gotten into a hit 5-person shooter game, causing your time on it to increase and your grades to decrease. Your teacher calls you in one day from class to tell you that, if you want to stay at your college, you need to improve your grades and get at least top 5 in the class by the end of the semester to keep the scholarship. 

Unfortunately, a new season of the game just started and you promised your only friend that you would rank up to Diamond or else they would stop being your friend forever. If you want to stay in your school, but you also want to keep the only friend you have, you have to find a way to manage your time in both studying and playing competitive ranked.]

As this project gives me a lot of creative freedom, I'm excited to mix comedic storytelling with coding to produce a complete project by the end of this. I've made video games in the past, but never directly inside Java before. I hope to learn a lot from this project! 

## User Stories

This application will have the following user stories: 
- As a user, I want to be able to create a sticky note collection and specify its name. 
- As a user, I want to be able to create a sticky note and specify its topic and content.  
- As a user, I want to be able to select a sticky note collection and view a list of the sticky notes with all the note titles and note contents.
- As a user, I want to be able to select a sticky note and edit the content after the note has been created.
- As a user, I want to be able to have the option to save the entire state of the application (the notes, note collections, friendships with npcs) to file
- As a user, I want to be able to have the option to reload that state from file and resume exactly where I left off in the save

## Instructions for End User

Creating a Sticky Note Collection
- Either click "new game" if there is no save file, or click "load game" if there is already a previous save
- Click on the button, "manage notes"
- Click on the button, "add collection" 
- Write the collection name in the text box provided
- Congratulations! You added a new Note Collection

Creating a Sticky Note
- Either click "new game" if there is no save file, or click "load game" if there is already a previous save
- Click on the button, "manage notes"
- Click on the button, "add note" 
- Write the note title in the text box provided
- Write the note content in the text box provided 
- Write the collection index (0, 1, 2...) in the text box provided. If no such index exists, no note will be created 
- Congratulations! You added a new Note 

Viewing Notes
- Click on the button, "manage notes"
- Click on the button, "view notes"
- Write the collection index you want to view
- Click on the button, "view notes" to see all notes in the selected collection
- Congratulations! You can now read the notes stored in that collection

Editing a Note
- Click on the button, "manage notes"
- Click on the button, "edit note"
- Write the collection index and the note index for note you want to edit.
- Write new content for the note
- Congratulations! Your note has been updated.

Saving and Loading Notes
- Click on "save game" to save your current notes, player, and collections.
- Click on "load game" to load your previously saved notes, player, and collections.
- This ensures your notes are saved between sessions.

Visual Component
- Open the application
- The tree photo splash art is the visual component

## Phase 4: Task 2
Here is an example of what the event log looks like.

application logged events:
Fri Mar 28 16:02:57 PDT 2025
    new character added to metCharacters
Fri Mar 28 16:02:57 PDT 2025
    new character added to metCharacters
Fri Mar 28 16:02:59 PDT 2025
    new character added to metCharacters
Fri Mar 28 16:02:59 PDT 2025
    new character added to metCharacters
Fri Mar 28 16:02:59 PDT 2025
    new character added to metCharacters
Fri Mar 28 16:03:00 PDT 2025
    character event increased by 1
Fri Mar 28 16:03:03 PDT 2025
    player studied
Fri Mar 28 16:03:05 PDT 2025
    player socialized
Fri Mar 28 16:03:12 PDT 2025
    player gamed
Fri Mar 28 16:03:16 PDT 2025
    player exercised
Fri Mar 28 16:03:18 PDT 2025
    player showered
Fri Mar 28 16:03:18 PDT 2025
    player slept
Fri Mar 28 16:03:20 PDT 2025
    character event increased by 1
Fri Mar 28 16:03:23 PDT 2025
    player slept
Fri Mar 28 16:03:33 PDT 2025
    note collection added
Fri Mar 28 16:03:43 PDT 2025
    note added to note collection!
Fri Mar 28 16:03:58 PDT 2025
    content replaced with new content!

## Phase 4: Task 3
Looking at the UML class diagram, one thing that stands out is that some classes—especially GameLoop—are doing a little too much. It’s handling a bunch of different tasks, which makes things harder to maintain and update. If I had more time, breaking things up a bit would make the design way cleaner and easier to work with.

One improvement I would consider adding would be adding a GameController class. Instead of GameLoop managing everything, GameController could sit between it and other important parts like CharacterManager, GameState, and NoteFolder. This would let GameLoop focus purely on running the game, while GameController handles all the communication between different pieces. Sure, it adds a little extra complexity, but in the long run, it would make updates and debugging way smoother. Definitely a tradeoff worth considering!

## Credits
- In SaveReader, SaveWriter, and all related Json classes, I referenced the following github: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
- In Event and EventLog, I referenced the following github: https://github.students.cs.ubc.ca/CPSC210/AlarmSystem 