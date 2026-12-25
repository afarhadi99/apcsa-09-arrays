# AP CSA — Assignment 09: Arrays, Data and Files
**Arrays, traversals, array algorithms, arrays of objects, data sets, and reading text files. Sessions 50-55.**

Yeshivah of Flatbush · AP Computer Science A · 2026-27

---

## How to work

1. **Fork** this repo to your own account (Fork button, top right).
2. Open your fork in a **Codespace** (green Code button > Codespaces tab > Create codespace on main).
3. Do the exercise in class, then the homework. **Commit with a real message** and push.
4. Submit the URL of **your fork** (it must have your username in it) in Google Classroom.
5. Stop your Codespace when you are done.

## Exercises

| Session | File | Type | Name |
|---|---|---|---|
| S50 | `src/ClassScores.java` | Classwork | ClassScores |
| S50 | `src/TemperatureLog.java` | Homework | TemperatureLog |
| S51 | `src/ScoreCurve.java` | Classwork | ScoreCurve |
| S51 | `src/TraversalSet.java` | Homework | TraversalSet |
| S52 | `src/GradeAnalyzer.java` | Classwork | GradeAnalyzer |
| S52 | `src/StepCounter.java` | Homework | StepCounter |
| S53 | `src/Roster.java` | Classwork | Roster |
| S53 | `src/ProductShelf.java` | Homework | ProductShelf |
| S54 | `src/SleepStudy.java` | Classwork | SleepStudy |
| S54 | `exercises/DataEthics.md` | Homework | DataEthics |
| S55 | `src/ScoreFile.java` | Classwork | ScoreFile |
| S55 | `src/TempStats.java` | Homework | TempStats |

## Traps to watch for

- **Last index is length - 1.** scores[length] crashes.
- **The enhanced for gives you a copy.** Use an index to change the array.
- **An array of objects starts full of null.** Check before you call a method.
- **Run file programs from the repo root:** `java src/ScoreFile.java`. That is where scores.txt and temps.txt are.

Slides for every session are in the [apcsa-slides](https://github.com/afarhadi99/apcsa-slides) repo.
