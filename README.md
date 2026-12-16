1) This project simulates a microbial colony in a Petri dish using discrete time steps. The `Microbe` class represents an individual organism: its attributes are validated, energy is consumed during its life cycle, microbes can feed (up to a maximum of 100 energy units), divide when their energy reaches 80 units or more, and die if their energy drops to zero or below. The `PetriDish` class stores microbes in a fixed-size array and manages the simulation via the `tick()` method; it also handles feeding, statistics gathering, and the removal of "dead" microbes through the `removeDead()` method. The `Main` class demonstrates the development of the colony over several time steps, including the handling of invalid input, processes of division and death, and the output of final statistics. The `PetriTests` class is designed to verify the system's correctness under normal, boundary, and erroneous conditions.


3) ![img.png](img.png)


![img_1.png](img_1.png)
4) Why are there no setters for species, energy, and generation?
species is final because a microbe's biological species is determined at creation and never changes during its lifetime. energy and generation represent internal simulation state that must only change through controlled biological actions (eat(), live(), and divide()), preventing external code from breaking domain invariants or setting arbitrary values.

Why does tick() save before, even though a daughter (energy ≤ 50) could not divide in its first tick anyway?
Saving int before = count; before the loops fixes the exact boundary of microbes that existed at the start of the current tick. Even though a newly created daughter currently has energy at most 50 and would return false in canDivide(), iterating only up to before prevents processing newly appended cells in the same tick and keeps the simulation logic safe and predictable if division thresholds or energy rules ever change.

I initially made several logic and boundary-check mistakes (such as index shifting when removing consecutive dead microbes in removeDead() and handling Double.NaN in setSize()), and with the help of AI review, I identified the root causes and fixed them myself.


5)There were a great many errors in my initial implementation and documentation; I used Gemini, Claude Code, and ChatGPT to analyze my code, identify issues with edge cases, and get recommendations on how to fix them correctly.
