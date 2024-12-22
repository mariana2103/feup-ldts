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

- [Mocks](#Mocks)
- [Controls](#Controls)
- [List of features](#List-of-features)
- [General UML](#general-UML)
- [Design Patterns](#Design-patterns)
  - [Model-View-Controller](#code-structure)
- [Testing](#testing)

## MOCKS

**Scenery**

<img src="mockups/garden_mockup.png" style="width: 70%; height: auto;" alt="abstract_factory"/>


**Winston: pt.up.fe.blindfolded.Main character**

<img src="mockups/winston_showcase.gif" style="width: 35%; height: auto;" alt="abstract_factory"/>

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

## GENERAL UML
<p >
  <img src="UML/GeneralUML.png" style = "width = 100%;" alt="General_UML"/>
</p>

**Note**: ElementViewer is an Interface, and is implemented in WinstonViewer (not PlayerViewer), TileViewer, and GameObjectViewer (instead of MobViewer and ObjectViewer). 

## DESIGN PATTERNS

### Code Structure
#### Implementation

<p >
  <img src= "UML/MVC.png" style = "width = 60%;" alt="MVC"/>
</p>


#### Problem in Context

In a game where scenes change frequently and new objects are introduced for interaction, it’s crucial to have a well-designed system to manage instance creation. Without proper control, multiple instances of the same resource or component could be created, leading to inconsistencies or inefficiencies. Ensuring that only one instance of a resource or component is active at any time is key to solving this problem.

#### The Pattern

The solution consists in using the **Singleton pattern**, commonly used to ensure a class has only one instance and provides global access to it. It's useful for managing shared resources,like a configuration manager, where multiple instances would lead to inconsistency or resource conflicts.
A typical implementation involves:
- A private static variable to hold the unique instance.
- A public static method to provide access to that instance, ensuring  it's only created once.

#### Consequences

Using the **Singleton pattern** ensures a single, consistent instance of a class, making it ideal for managing shared resources. However, it can introduce global state, complicating testing and debugging. Overuse of Singleton can lead to tightly coupled code, reducing flexibility. It may also become a bottleneck, affecting performance in large systems. Additionally, it creates a single point of failure, which can impact system reliability.

#### Implementation

**Character**

<div style="display: flex; justify-content: center;">
  <img src= "UML/Singleton.png" style= "width = 30%;" alt="Singleton"/>
</div>

**State** 

<div style="display: flex; justify-content: center;">
  <img src= "UML/SingletonState.png" style="width = 30%;" alt="Singleton"/>
</div>

#### Problem in Context

In a game where the player explores a house and picks up objects, the game’s state changes based on the objects the player picks up and interacts with. The game involves different rooms, and each room contains various objects that the player can pick up, examine, or use. The state of the game should reflect the player’s actions and which objects are in the player's inventory.

#### The pattern

The solution involves implementing the **State Pattern** to manage different game states such as exploring rooms, picking up objects, and examining them. Each state encapsulates the logic for specific player actions. The game transitions between these states based on player input, so when the player interacts with objects, the current state changes accordingly, enabling smooth gameplay progression and state management. 

#### Consequence

Implementing the **State Pattern** improves maintainability and extensibility by organizing behavior into distinct state classes, making it easier to add new states without modifying existing code. It also enhances code readability by clearly separating state-specific logic.\
Nevertheless, it introduces complexity and an increase in the number of classes, which can make the code harder to navigate. Managing state transitions can become challenging, leading to potential bugs and difficulties in debugging. Additionally, the pattern may incur performance overhead due to extra memory usage and gameObject management.

#### Implementation

**State UML**

<p >
  <img src= "UML/State.png" style=" width = 30%;" alt="State"/>
</p>

**State Diagram**

<p >
  <img src= "UML/GameState.png" style=" width = 80%;" alt="State"/>
</p>


#### Problem in Context

In Blindfolded, the player is in a house and needs to move between rooms and  interact with objects.  When the player presses the interact key near an item, it is added to their inventory, and every change needs to update the state of the item and the room. 

#### The pattern

The **game loop** handles player movement and interactions, constantly checking for input. The game logic checks if any items have been collected, and if so, updates the state of other elements of the room. The loop also continuously updates the game world, rendering the player, items, and the room. It ensures that the player's progress is reflected in real-time.

#### Consequence

The game loop ensures that input (like movement and item collection) is processed continuously. This means that the player receives immediate feedback based on their actions, leading to a smooth and interactive experience. However, since the loop runs repeatedly and checks for input and updates, performance could become a concern.

#### Implementation

<p >
  <img src= "UML/GameLoop.png" style=" width = 30%;" alt="Game_loop"/>
</p>


#### Problem in Context

When thinking about the implementation of our game, we realized there was a need to manage multiple controllers, each responsible for handling a specific state of the game (e.g., start menu, gameplay, quiz, game over). This design choice allows the system to process user inputs and update the view differently depending on the game’s state.

#### The pattern

To address this, we decided to use the **Abstract Factory** pattern. This pattern allows the game to instantiate controllers based on the current state without needing to reference specific controller classes. This design abstracts away the instantiation details, enabling the system to request controllers through a single interface rather than managing them individually.

#### Consequence

By using the **Abstract Factory** pattern, the codebase gains flexibility and modularity in several ways like easier maintenance and expansion, and reduced coupling and encapsulation of instantiation logic. Using the Abstract Factory pattern in this context results in a cleaner, more adaptable codebase that can evolve with the game’s requirements.

#### Implementation

<p >
  <img src= "UML/AbstractFactory.png" style=" width = 80%" alt="abstract_factory"/>
</p>


## TESTING

To execute the Testing properly we excluded pt.up.fe.blindfolded.Game classes. The pt.up.fe.blindfolded.Game class executes the main function and runs the game loop, so testing it would be pointless and could cause some issues.

**Gradle**

<p >
  <img src= "Testing/CoverageReport.png" style=" width = 80%" alt="coverage_report"/>
</p>


