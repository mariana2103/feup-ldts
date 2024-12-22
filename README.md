<h1 >
  LDTS_t04g07 - Blindfolded
</h1>

<p >
</p>

Blindfolded is a 2D exploration game where the player controls a rookie cop and detective Winston F. Scholes, who must investigate a house where the murder of Louise Rosewaters, a known Hollywood actress and model, allegedly happened. By exploring the house, interacting with objects and solving puzzles, the player will get closer to solving the case. The knowledge acquired through exploring is then tested by Winston’s boss.

><p>
>Project developed by Leonor Matias (up202303772@fe.up.pt) Mariana Almeida (up202405731@fe.up.pt) and Tomás Salgueiro (up202305511@fe.up.pt)
></p>



## MOCKS

**Scenery**

<img src="docs/mockups/garden_mockup.png" style="width: 70%; height: auto;" alt="abstract_factory"/>


**Winston: pt.up.fe.blindfolded.Main character**

<img src="docs/mockups/winston_showcase.gif" style="width: 35%; height: auto;" alt="abstract_factory"/>

## CONTROLS

`D`: Moves the player to the right.

`A`: Moves the player to the left.

`W`: Moves the player up.

`S`: Moves the player down.

`E`: Makes the player interact with the objects and confirm choices.

`ESC`: Press ESC to quit.

## List of features:

**pt.up.fe.blindfolded.Main Menu Screen** - Simple menu screen when launching the game. Displays the game’s name, and data about the last run. If there wasn’t one, a text box with "PRESS (E)" is displayed instead. “NEW GAME (E)” is displayed at the bottom. When pressing ‘E’ the game starts.\
**Text boxes** - Any text information like characters speech, objects description and additional info in-game, is displayed inside text boxes.\
**Player movement** - The character moves with ‘WASD’ keys.\
**Object Interaction** - When walking past an gameObject the player can interact with, text at the bottom appears, incentivizing the player to press ‘E’. By doing that, the player has access to the gameObject’s description. The item is then automatically added to the inventory. (To determine whether it will be accessible any time or not).\
**Mobs interaction** - The mobs attack the player by touch, slowing the movement speed by X%. (To determine percentage).\
**Leaving the house condition** - When trying to leave the house, the player is asked if he wants to leave (This is a definitive decision for this run). If the player picks “No”, he can continue exploring. If “Yes” is picked, the player leaves the house.\
**Quiz** - After leaving the house, a quiz about the murder is triggered. Player has 3 chances to get questions wrong. The game ends with a win, if the player gets less or equal to 3 questions wrong, and with a loss if the answer to 4 questions are wrong.\
**Final Screen (W OR L)**- Depending on the ending, a screen displaying “You Solved the case” or “Rookie Mistake” should appear with a “PLAY AGAIN (E)” and “QUIT(Q)”, that restarts the game and quits the game, respectively.

