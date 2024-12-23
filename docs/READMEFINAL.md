<h1 >
  Blindfolded - LDTS_t04g07
</h1>

<p >
</p>

Blindfolded is a 2D exploration game where the player controls a rookie cop and detective Winston F. Scholes, who must investigate a house where the murder of Louise Rosewaters, a known Hollywood actress and model, allegedly happened. By exploring the house, interacting with objects and solving puzzles, the player will get closer to solving the case. The knowledge acquired through exploring is then tested by questionare.

><p>
>Project developed by Leonor Matias (up202303772@fe.up.pt) Mariana Almeida (up202405731@fe.up.pt) and Tomás Salgueiro (up202305511@fe.up.pt)
></p>

## List of implemented features:

- **Connection of scenes** - The game has, essencially, 4 states (Menu Screen(s), Opening Scene, Exploration Gameplay and
Questionaire Gameplay. We ensured gameplay flows smoothly throught these states according 
to player's input.
- **Player control** - The player may move with the keyboard control (using W, A, S, D keys) and interact 
with objects (E) and confirm choices using Enter.
- **Collisions detection** - Collisions between different objects are verified. (Ex: Player, Walls, NPCs 
(like Dog and Ghost)).
- **Npc's interaction** - NPC's manipulate player's movement and its speed.
- **Different locations** - During the Exploration Gameplay, the player has up to 6 interior and exterior 
environments to explore and about 20+ unique objects to interact with and/or get information from.
- **Object interaction** - Information about that objects is displayed when the player walks by them. The player is encouraged to interact with objects through (E), as he approaches an 
interactable object, text pops up telling him to do so. 
- **Location transition** - The player is able to move from a room/location to another smoothly.
- **Animations** - Player movement is acknowledged through different character animation in all directions 
(excluding diagonal), plus idle positions. All NPCs have different animations for different states.
- **Object collection** - The possession or not of certain objects limits what type of interaction 
the player gets to experience with other elements in the map, encouraging the full exploration of the map. 
- **Questionaire Implementation** - The knowledge acquired in the Exploration Gameplay is then tested through 
a 10 question questionaire. The success in finishing the questinaire with less than 3 questions wrong is 
what determines if the player "Won", and solved the case, or not.
---
- **RoomBuilder** - Class that's responsible for loading level data from text files formatted with specific characters. 
It facilitates the creation of tiles and other elements needed for different scenes or levels. 
Additionally, it simplifies making layout adjustments by editing the text files.
- **SpriteLoader and Sprite** - These classes handle the loading of PNG images into the game. It enables pixel-by-pixel rendering of these images on the screen using the Lanterna library. 
This functionality is applied to various game elements, including the player character, tiles, 
walls, any object that's visible and even NPC's.

## GENERAL UML
<p >
  <img src="UML/GeneralUML.png" style = "width = 100%;" alt="General_UML"/>
</p>

## DESIGN

#### Problem in context - Code Stucture:
The game deals with multiple different elements and classes with different purposes, different behaviour
and different appearence. It also has different gamestates as discussed in the list of features. 
As a way to keep all of this organized, easier to understand, and modify, a few patterns were implemented.

#### The Pattern - MVC:
The project applies the Architectural Pattern, specifically the Model-View-Controller
(MVC) style.

#### Implementation
In terms of implementation, the project introduces several classes with distinct responsibilities:
- Model classes store the data;
- Controller classes handle the game's logic;
- Viewer classes manage the visual representation on the screen.
These classes interact with each other as depicted in the following UML diagram:
<p >
  <img src= "UML/MVC.png" style = "width = 60%;" alt="MVC"/>
</p>

#### Consequences
The MVC pattern cleanly separates concerns, which leads to better organization of the code. 
The Model, View, and Controller have distinct responsibilities, making the game easier to understand and maintain, 
more flexible, easier to test and debug, and most importantly in a group setting: allowing us as developers
to work on one part of the system (e.g., the user interface) without affecting the others.
However, we sometimes felt this separation introduced a new layer of complexity, as it increases the number of classes and 
the interactions between them, that sometimes feelt forced.
---
#### The Pattern - State Pattern:
The project applies the State Pattern, a behavioral design pattern that allows an object 
to modify its behavior when its internal state changes.
Through an abstract state class, this pattern allows us to represent the game states as its subclasses.

#### Implementation
In terms of implementation, the code has 4 state subclasses that depict different game "moments" (aka. states), implementing each the 
logic behind each state.
- MenuState
- OpeningSceneState
- GameplayState
- QuestionaireState

These classes interact with each other as depicted in the following UML diagram:

**State Diagram**
<p >
  <img src= "UML/states_blindfolded.png" style=" width = 80%;" alt="State"/>
</p>

As depicted in the UML, a Menu that allows for a Start/Retry or Exiting 
is (or can be called) from other states excluding OpeningSceneState. This means the states are 
responsible for the state transitions, based on the user's input.
If not called during the GameplayState, the game follows a smooth (Starting)Menu -> OpeningScene -> Gameplay -> Questionaire -> (End)Menu streamline.

#### Consequences
The State Pattern provides a clear and organized way of handling the game’s different states . 
The behavior of the game changes as the state changes, and each state is encapsulated in its own class, resulting 
in cleaner, more modular code where each state has its own responsibilities.
---
#### Problem in Context
In a game, the flow of the game’s execution often involves continuously updating the game state, processing user input,
and rendering visual updates to the screen. Managing these operations in a structured and efficient way is crucial, 
especially when it comes to ensuring smooth gameplay and responsiveness.

#### The pattern
The **Game Loop** Pattern handles the continuous flow of the game by executing a set of tasks in a loop.
The pattern ensures that the game maintains a consistent update-render cycle, where the game’s 
logic is updated in one cycle (logic and state updates), and the game’s display is updated in another (rendering).

This loop generally involves three main stages:
- **Input Handling**: Captures user input (keyboard, mouse, gamepad, etc.).
- **Game Logic Update**: Updates the game state based on input, AI, physics, and other game mechanics.
- **Rendering**: Redraws the game world based on the new game state, updating the visual display.

#### Consequence

The game loop ensures that input (like movement and item collection) is processed continuously. This means that the player receives immediate feedback based on their actions, leading to a smooth and interactive experience. However, since the loop runs repeatedly and checks for input and updates, performance could become a concern.

#### Implementation

<p >
  <img src= "UML/GameLoop.png" style=" width = 30%;" alt="Game_loop"/>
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
Nevertheless, it introduces complexity and an increase in the number of classes, which can make the code harder to navigate. Managing state transitions can become challenging, leading to potential bugs and difficulties in debugging. Additionally, the pattern may incur performance overhead due to extra memory usage and object management.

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


