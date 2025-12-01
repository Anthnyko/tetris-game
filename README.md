# TCSS305-Group-4-Project

**Project:** TCSS 305 Tetris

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

**Meeting Agenda:** https://docs.google.com/document/d/1Ztudej_HhRHkfsgdBnpFvFnIvo1dX_5yswO_psX-F2E/edit?usp=sharing

---

## 🚀 Sprint 2 Contribution:

### Luke:
For Sprint 2, Luke implemented the complete scoring system that tracks player progress and 
achievement throughout the game. He built upon Chris's initial ScoreComponent shell by adding 
all the core scoring logic and game state management. Luke implemented the traditional Tetris 
scoring algorithm where players earn 40 points for single line clears, 100 for doubles, 300 for
triples, and 1200 for the coveted Tetris (four lines at once). The scoring system includes a 
level multiplier that increases the challenge and rewards as players progress, with the level 
automatically advancing every 10 lines cleared.

Luke implemented the PropertyChangeListener interface in ScoreComponent, allowing it to respond
to game events in real-time. The component listens for GameEvent.RowsCleared events to update 
the score immediately when lines are cleared, and responds to GameEvent.GameStateChanged events
to reset all scoring data when a new game starts. This event-driven approach maintains clean
separation between the game model and the UI, following the architecture established by the team.

Luke also enhanced the visual presentation of the scoring panel with proper rendering using Graphics2D
and anti-aliasing for smooth text display. The panel shows the current score, level, and total 
lines cleared with clear formatting and appropriate font sizing. All implementation followed the
project's Checkstyle standards, with comprehensive use of named constants for all numeric values,
proper Javadoc documentation, and adherence to the team's coding conventions to maintain code 
quality and readability.

### Anthony:
During Sprint 2, Anthony implemented the New Game menu functionality, ensuring that players 
could seamlessly restart the game from the menu bar. He wired the menu item to the game controls
and timer, so selecting “New Game” not only reset the board state but also restarted the game 
loop at the initial speed. This addition gave the GUI a more professional feel and aligned the 
menu bar with expected user interactions in a polished application.

Anthony also took ownership of the Next Piece rendering in the side panel. He designed and 
integrated the component that visually displays the upcoming tetromino, subscribing it to property
change events from the model so that it updates reactively as the game state changes. This feature
improved gameplay clarity by allowing players to anticipate moves, and it demonstrated careful 
attention to event‑driven programming and Swing rendering. Together, these contributions strengthened 
both the usability and technical completeness of the Sprint 2 deliverable.

### Chris:
For Sprint 2, Chris implemented the core game board rendering system and keyboard controls
that bring the Tetris game to life. He built the `TetrisBoardComponent` from scratch, which
serves as the main visual display for the game, rendering both the currently falling piece
and the stack of frozen blocks at the bottom of the board. Chris also integrated full
keyboard support, allowing players to control piece movement using arrow keys, rotate pieces
with Z/X/Up keys, perform hard drops with the spacebar, and pause the game with P. This
required setting up proper key listeners and connecting them to the game model's control
interface to ensure responsive gameplay.

To support the rendering system, Chris created a comprehensive set of utility methods in the
`Util` class that centralize all drawing logic and can be reused across different
components. The `drawPiece()` method handles rendering individual Tetris pieces on the board
using the game's bottom-up coordinate system, while `drawFrozenBlocks()` renders the
accumulated stack of blocks.

Chris resolved bugs in the `NextPieceComponent` that were introduced in a merge from
Anthony's branch into the sprint2 branch. He rolled back the changes Anthony introduced and
reused Anthony's previous Tetris piece rendering logic from Sprint 1, but modified the API
to sync with game events. Chris moved this code into a `Util` class to abstract the
rendering logic from the `NextPieceDisplay` and keep the component pure. Chris updated the
`NextPieceComponent` to properly listen for game events and display upcoming pieces, fixing
rendering issues and ensuring the preview panel updates correctly when new pieces are
queued.

### Marc:
Marc refactored the code by moving the action listeners Chris originally implemented in the
TetrisBoardComponent up into the top-level GUI class, TetrisGui. He also experimented with 
logging game-state change events to better understand how the system was responding to user input.
Marc then attempted to animate the Tetris pieces but ran into difficulties. With Chris’s guidance
and troubleshooting help, he was eventually able to get the animation working.

## 💬 Sprint 2 Comments:
- Luke went ahead and did the score component during this sprint
