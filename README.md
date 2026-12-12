# VIT CGPA Calculator

A Java command-line utility built for **VIT (Vellore Institute of Technology)** students to compute semester GPA, predict updated CGPA, compare ETH course performance against class averages, and plan target GPAs.

## Features
- **Updated CGPA Calculator:** Combines your completed credits and current CGPA with your estimated semester GPA.
- **ETH Relative Performance Estimator:** Compares your CAT-1, CAT-2, Quizzes, and FAT scores against class averages, weighted by your course's theory-to-lab ratio.
- **Dynamic Semester GPA Calculator:** Keep adding subjects (credits + grade) without counting them upfront—just type `done` whenever you're finished to calculate your GPA using the complete VIT 10-point scale (`S` through `F`/`N`).
- **Target GPA Planner:** Calculates the exact GPA needed next semester to reach a desired CGPA and flags mathematically impossible targets.
- **Input & Edge-Case Protection:** Handles non-numeric inputs, invalid grades, and zero-credit edge cases gracefully.

## VIT Grading Scale

| Grade | S | A | B | C | D | E | F / N |
| :---: | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| **Points** | 10 | 9 | 8 | 7 | 6 | 5 | 0 |

## How to Run
Requires **JDK 8+** installed on your system:

```bash
git clone [https://github.com/Saatwikraj/VIT_CGPA.git](https://github.com/Saatwikraj/VIT_CGPA.git)
cd VIT_CGPA
javac VitCgpaCalculator.java
java VitCgpaCalculator