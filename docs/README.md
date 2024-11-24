<h1 >
  LDTS_t04g07 - Blindfolded
</h1>

<p >
</p>

Blindfolded is a 2D exploration game where the player controls a rookie cop and detective Winston F. Scholes, who must investigate a house where the murder of Louise Rosewaters, a known Hollywood actress and model, allegedly happened. By exploring the house, interacting with objects and solving puzzles, the player will get closer to solving the case. The knowledge acquired through exploring is then tested by Winston’s boss.

><p>
>Project developed by Leonor Matias (up202303772@fe.up.pt) Mariana Almeida (up202405731@fe.up.pt) and Tomás Salgueiro (up202305511@fe.up.pt)
></p>

## Table of Contents

- [Controls](#Controls)
- [List of features](#List-of-features)
- [General UML](#general-UML)
- [Design Patterns](#Design-patterns)
  - [Model-View-Controller](#code-structure)
- [Testing](#testing)

## CONTROLS

`D`: Moves the player to the right.

`A`: Moves the player to the left.

`W`: Moves the player up.

`S`: Moves the player down.

`E`: Makes the player interact with the objects and confirm choices.

`ESC`: Press ESC to quit.


## List of features:

**Main Menu Screen** - Simple menu screen when launching the game. Displays the game’s name, and data about the last run. If there wasn’t one, a blank box is displayed instead.  “NEW GAME (E)” is displayed at the bottom. When pressing ‘E’ the game starts.\
**Text boxes** - Any text information like characters speech, objects description and additional info in-game, is displayed inside text boxes.\
**Player movement** - The character moves with ‘WASD’ keys.\
**Object Interaction** - When walking past an object the player can interact with, text at the bottom appears, incentivizing the player to press ‘E’. By doing that, the player has access to the object’s description. The item is then automatically added to the inventory. (To determine whether it will be accessible any time or not).\
**Mobs interaction** - The mobs attack the player by touch, slowing the movement speed by X%. (To determine percentage).\
**Leaving the house condition** - When trying to leave the house, the player is asked if he wants to leave (This is a definitive decision for this run). If the player picks “No”, he can continue exploring. If “Yes” is picked, the player leaves the house.\
**Quiz** - After leaving the house, a quiz about the murder is triggered. Player has 3 chances to get questions wrong. The game ends with a win, if the player gets less or equal to 3 questions wrong, and with a loss if the answer to 4 questions are wrong.\
**Final Screen (W OR L)**- Depending on the ending, a screen displaying “You Solved the case” or “Rookie Mistake” should appear with a “PLAY AGAIN (E)” and “QUIT(Q)”, that restarts the game and quits the game, respectively.

## GENERAL UML
<p >
  <img src="UML/game.png" alt="game"/>
</p>

## DESIGN PATTERNS

### Code Structure

#### Problem in Context

When developing software that requires a user interface, it's crucial to establish a well-structured architectural pattern. The code should be organized in a way that promotes separation of responsibilities, ensuring that each part of the code handles a specific task. This avoids violations of the Single Responsibility Principle and keeps the system manageable.

To achieve this, we needed an approach that allows us to handle various parts of our game independently—such as processing user input, rendering graphics, and managing game logic.

#### The Pattern

To address these needs, we chose the Model/View/Controller (MVC) pattern, a commonly used design in graphical user interfaces (GUIs). This pattern breaks down the application into three distinct parts:

- **Model** – Represents the game's data, rules, and core logic.
- **View** – Renders the model's state and interacts with the controller based on user actions.
- **Controller** – Connects the model and view, processing user inputs and updating the model accordingly.
With this pattern in mind, we began by creating initial classes and methods for each section of the game. After integrating and refining our code, we established the core game components. The MVC pattern allowed us to make further adjustments smoothly, as the components were well-isolated and could be modified without extensive interdependencies.

#### Consequences

As previously discussed, applying this architecture pattern enables cleaner code organization and separation of responsibilities, which minimizes the likelihood of one change causing issues in other parts of the code. This modular structure is especially beneficial when making updates or expanding the game, as each component operates more independently, allowing for simpler adjustments and reducing the chance of conflicts across the codebase.

#### Implementation

<p >
  <img src= "UML/MVC.png" alt="MVC"/>
</p>



## TESTING

