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

This is the starter code template for TCSS 305 assignments.

Included:

- Checkstyle rule structure
- IntelliJ Clean-code rules
- Package structure
- Driver class with LOGGER object and examples
- Unit test folder
- `.gitignore` and `README.md`

**Meeting Agenda:** https://docs.google.com/document/d/1fz2zBmRR32lLHbaaWluuMA9Xiy_md6N_UrZIApUZCQA/edit?usp=sharing

---

## 🚀 Sprint 1 Contribution:

### Luke:
Luke took the role of Meeting Manager and kept us on track throughout the meeting. 
Made sure to communicate his worries and allow for other members to speak up and 
have clear communication on the ideas and plans for future sprints. Luke proposed 
the division of labor for the project and made sure the group was on track.
### Anthony:
Anthony implemented the next piece display and created the menu bar. He took the initiative
to figure out how to render Tetris pieces to the GUI. His work on the next piece display
became the foundation for how Chris implemented rendering logic for the Tetris board.

Anthony also discovered how to center a Tetris piece within the display. He calculated the
bounding box of the piece and used that information to position it accurately.
### Chris:
Chris developed the Tetris board and centralized the rendering logic for drawing pieces and
frozen blocks inside a utility class. He also created a `style` package containing the GUI's
style definitions, including widths, colors, and other layout details.

Chris built the main GUI layout by creating a dedicated `JPanel` for the Tetris board, 
next piece display, and score display. He managed all GitHub pull requests, preventing merge 
conflicts and keeping collaboration smooth.

He created a static logger for the entire project, added key listeners to the Tetris board,
and implemented the game timer. The Swing timer was synchronized with the game controls so
that the game advances by one step per second.

### Marc:
Marc resolved checkstyle errors and refined several style details for the game. He also
worked on the Tetris board and experimented with animating Tetris pieces using the key
listeners and rendering logic that Chris created.
---

## 💬 Sprint 1 Comments:
- The group worked ahead of schedule and has already started implementing sprint 2 features. 
