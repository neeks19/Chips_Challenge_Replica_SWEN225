# App Manual Testing

---

## Test ID: 2b16c025
**Tested:** MenuScreen loads  
**Outcome:** Passed

---

## Test ID: 779e0cc6
**Tested:** Interactable buttons  
**Outcome:** Passed

---

## Test ID: a5dd2eff
**Tested:** Chap is able to move with keypresses  
**Outcome:** Passed

---

## Test ID: b1578f14
**Tested:** Timer visuals and menu buttons work  
**Outcome:** Passed

---

## Test ID: 77900212
**Tested:** Pass keypresses to recorder  
**Outcome:** Passed

---

## Test ID: ff3a45c4
**Tested:** GameScreen takes in a Game parameter to load level  
**Outcome:** Failed  
**Notes:** LevelHandler wasn't creating a new GameScreen when loading the Game.

---

## Test ID: 7cbb082b
**Tested:** LevelHandler creates a new GameScreen after loading level  
**Outcome:** Passed

---

## Test ID: 5ec56b06
**Tested:** Controller uses MazeView to move Chap instead of moving Chap directly  
**Outcome:** Failed  
**Notes:** When tiles loaded, Chap moved multiple tiles at once.

---

## Test ID: d85fbaaa
**Tested:** Chap moves one tile at a time  
**Outcome:** Passed  
**Notes:** Made Chap stay in center.

---

## Test ID: d6157548
**Tested:** Recorder saves player actions  
**Outcome:** Passed

---

## Test ID: 046e73cd
**Tested:** Movement sounds work  
**Outcome:** Passed

---

## Test ID: 9708f50f
**Tested:** Controller’s playRecording method works  
**Outcome:** Passed

---

## Test ID: 97ae5c51
**Tested:** Recorder can slow down, speed up, pause, and play  
**Outcome:** Passed

---

## Test ID: 70d35e42
**Tested:** Level 2 loads after finishing Level 1  
**Outcome:** Failed  
**Notes:** Previous window wasn’t deleted when loading Level 2.

---

## Test ID: 4b63c639
**Tested:** Deletes previous window when creating new level  
**Outcome:** Passed

---

## Test ID: e0442449
**Tested:** Buttons for saving and loading game  
**Outcome:** Passed

---

## Test ID: 9185cdaa
**Tested:** LoadRecording button fixed after recorder update  
**Outcome:** Passed

---

## Test ID: 50e4fc2e
**Tested:** Inventory displays and shows item images  
**Outcome:** Passed

---

## Test ID: 9fe1e880
**Tested:** Recorder buttons all work after update  
**Outcome:** Passed

---

## Test ID: 7db0a3f2
**Tested:** Player can only move once per tick  
**Outcome:** Passed

---

## Test ID: f7148970
**Tested:** Game pauses during save/load  
**Outcome:** Passed

---

## Test ID: db31bba4
**Tested:** Death popups work  
**Outcome:** ✅ Passed

---

## Test ID: 86ed8487
**Tested:** Victory screen works  
**Outcome:** Passed

---

## Test ID: d3ce60ab
**Tested:** Sounds for winning and death  
**Outcome:** Passed

---

## Test ID: 5d2bc8d3
**Tested:** Ambience sound works  
**Outcome:** Passed  
**Notes:** Does not stop playing when level is finished.

---

## Test ID: 15414605
**Tested:** Save level number for printing  
**Outcome:** Passed

---

## Test ID: 050a0633
**Tested:** Ambience sound and screen duplication fix  
**Outcome:** Passed

---

# List of Issues

- [Issue #10](https://gitlab.ecs.vuw.ac.nz/course-work/swen225/2025/project1/team1/team1-chips-challenge/-/issues/10)  
- [Issue #12](https://gitlab.ecs.vuw.ac.nz/course-work/swen225/2025/project1/team1/team1-chips-challenge/-/issues/12)  
- [Issue #14](https://gitlab.ecs.vuw.ac.nz/course-work/swen225/2025/project1/team1/team1-chips-challenge/-/issues/14)  
- [Issue #17](https://gitlab.ecs.vuw.ac.nz/course-work/swen225/2025/project1/team1/team1-chips-challenge/-/issues/17)
