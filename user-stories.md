# User Stories

| NR.   | As a … | I want to…                                                                  | so that…                                  | Acceptance                                                                                                                                                                 |
|-------|--------|-----------------------------------------------------------------------------|-------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **1** | player | have a grid                                                                 | I can place my "X and Os" on it           | - Grid size is 3×3 fields<br>- Grid can be printed on the console<br>- Grid is printed like in the example (*1)                                                            |
| **2** | player | set my player on a specific position within the grid by entering Row & Column | a game can be started                     | - One X or O player can be set on the grid<br>- Input to the console should be: Row:Column (*I)<br>- Error on wrong input (*E)<br>- Grid is printed like in the example (*2) |
| **3** | player | alternately place the marks X and O in one of the nine spaces in the grid   | I can play against an enemy               | - Game rules should be followed<br>- The game detects a win or draw (*3)<br>- A new round can be started by pressing Enter                                                 |
| **4** | player | track my winning stats                                                      | I can see who is the better player        | - Stats are printed on the console line when pressing “p” (*P) at any time during the game                                                                                 |
| **5** | player | end the game                                                                | I can continue my application at any time | - Game can be closed by pressing “e” at any time during the game                                                                                                           |

---

# Console Examples

### (*1) Empty Grid
```code
    |   |    
-------------
    |   |    
-------------
    |   |    

```


### (*2) Grid with one Mark

```code
    |   |    
-------------
    | X |    
-------------
    |   |    

```

### (*3) Grid with a winner

```code
  X | X | X  
-------------
  O | O | X 
-------------
  O |   | O  

X won. Press enter to start a new round
```

### (*I) Input (Grid starts at 1:1)
```code
X: Please enter the position of your player (Row:Column):

Example: “2:2” places the X in the middle center field

Example Error (*E):
Input 4:3
The inserted field is not valid. Try again:
```

### (*P) Stats
```code
Stats:
X wins: ___
Y wins: ___
Press enter to remain…
```


### Note

Please clear the console after each action to display a clean view without scrolling.
