Pacman Java Project
A Java-based implementation of Pacman focusing on Object-Oriented Programming (OOP) and authentic Ghost AI.

Technical Highlights
Advanced Ghost AI: Mimics original arcade behaviors:

Blinky: Direct pursuit.


Pinky: Intercepts by aiming 4 tiles ahead.

Inky: Vector-based flanking using Blinky and Pacman's positions.


Clyde: Proximity-based logic (chase/retreat).


OOP Architecture: Uses an abstract Entity class and inheritance for clean, reusable code across all characters.

State Management: A GhostManager handles real-time transitions between CHASE, SCATTER, EXIT, and FRIGHTENED modes.


Game Engine: Custom 60 FPS game loop with collision detection and tile-based movement.

Technologies
Java 17+

Swing & AWT for graphics

Git for version control
