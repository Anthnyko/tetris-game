# TCSS305-Group-4-Project

**Project:** TCSS 305 Tetris Game

**Quarter:** Autumn 2025

## 📌 Group Members:
- Luke
- Anthony
- Chris
- Marc

---

## 📄 Project Information

Included:

- Checkstyle rule structure
- IntelliJ Clean-code rules
- Package structure
- Driver class with LOGGER object and examples
- Unit test folder
- `.gitignore` and `README.md`

**Meeting Agenda:** [https://docs.google.com/document/d/1Ztudej_HhRHkfsgdBnpFvFnIvo1dX_5yswO_psX-F2E/edit?usp=sharing](https://docs.google.com/document/d/1ivlyBQgnArUzukXP_PWhs2-i5x-xLCSvsqhdR6JqN3c/edit?tab=t.0)

---

## 🚀 Sprint 3 Contribution:

### Luke:
[Fill in]

### Anthony:
I contributed to strengthening both the backend reliability and the overall usability of our
Tetris project. On the backend side, I designed and implemented the Panic Mode feature, which 
introduced new game state transitions and coordinated Observer notifications to ensure smooth 
integration with the existing event system. I also refactored helper methods to reduce parameter
overload, maintained synchronized IntelliJ/Git project states across devices, and kept our commit 
history clean with clear changelogs. These efforts improved the stability of the codebase and 
made it easier for teammates to integrate new features without conflicts.

On the frontend, I focused on improving the look and feel of the game’s interface. I enhanced 
the ScoreComponent by adding a gradient background and centering the text to make the scoreboard
more visually engaging. I also added consistent borders to all panels to create a cohesive HUD‑style
design, ensuring that the interface felt polished and professional. These changes elevated the user 
experience without altering the core gameplay, giving the project a more finished and unified appearance.

In addition to styling improvements, I implemented an “Exit Game” button to give players a clear and 
accessible way to close the application. This small but important feature added convenience and usability, 
rounding out the project’s interface enhancements. My contributions balanced technical depth with UI/UX
polish, resulting in a game that not only runs smoothly but also feels more user‑friendly and visually 
consistent.

### Chris:
Chris worked on resolving merge conflicts in the `AudioPlayer` class that arose when he and
his teammate implemented the same audio feature differently. His teammate had created an
instance-based approach with a constructor that pre-loaded background music, while Chris
implemented a static utility pattern for global audio management. After reviewing both
approaches, Chris determined that the static pattern was more appropriate for the
application's needs, as it provided cleaner state management across the entire game and
eliminated the need to pass `AudioPlayer` instances between components.

Chris integrated the `AudioPlayer` utility throughout the `TetrisGui` class, adding
background music that loops continuously during gameplay and sound effects for various game
events including line clears, piece drops, pause actions, and game over. He implemented a
mute toggle feature accessible via the `M` key that properly stops all active audio clips
when enabled and restarts background music when disabled. The audio system intelligently
handles game state changes, stopping music during pause and game overstates while resuming
it when gameplay continues.

Additionally, Chris implemented the scoring system in the `ScoreComponent` class following
traditional Tetris rules with level multipliers, where players earn points based on the
number of lines cleared simultaneously (40 to 1200 points base, multiplied by current level)
plus 4 points for each piece that freezes. He configured the game's progressive difficulty
system using an array of delay values that mirror classic NES Tetris timing, causing the
game to speed up as players advance through levels by clearing lines. The speed progression
starts at 800ms per drop at level 1 and eventually reaches 17ms at level 30 and beyond,
creating an increasingly challenging experience.

### Marc:
Marc worked with Chris to implement his own version `AudioPlayer` and integrated a function 
to pause the background track while the game is paused and ensured that the audio should be 
muted when the mute button was pressed. He also implemented certain event methods to the
`TetrisGui` class that corresponded to the RUN and PAUSE state of the game. Marc also mainly
assisted his teammates through the in-person meeting where he provided feedback and solutions
to possible errors the project had. He also worked on a few of the sound files and made some 
of them from scratch.

Most of Marc's work isn't currently implemented into the project, however he has stated that
he has experimented with adding a high score functionality by making a .txt file that includes
saved information about the score. He couldn't finish them in time, so it was scrapped. 

## 💬 Sprint 3 Comments

- **WARNING:** Background music may be a little loud on some systems; adjust system volume as needed.

### Required Features Implemented:

- **FE: Music / Sound**
  - Background music loops continuously during gameplay.
  - Sound effects triggered for key events:
    - Hard drop
    - Frozen blocks
    - Lines cleared (different SFX for 1, 2, or 3+ rows)
  - Mute toggle (press **M**) stops all music and sound effects immediately.

### Extra Features Implemented:

- **BE: Panic Mode**
  - The game dynamically enters **WORRY** or **PANIC** states based on frozen block height.
  - **Visual Effects:**
    - The board displays an animated, pulsating inset border gradient:
      - **WORRY** state: yellow gradient overlay.
      - **PANIC** state: red gradient overlay.
    - Gradient pulses smoothly using an ease-in-out cubic animation for immersive tension.
  - Background music continues looping unless muted.

