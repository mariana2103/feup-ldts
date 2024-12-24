<h1 align="center">
  Blindfolded - LDTS_t04g07
</h1>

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
- **Npc's interaction** - NPC's like dogs manipulate the player's movement.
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
- **RoomBuilder** - Class that's responsible for loading level data from text files formatted with specific characters. 
It facilitates the creation of tiles and other elements needed for different scenes or levels. 
Additionally, it simplifies making layout adjustments by editing the text files.
- **SpriteLoader and Sprite** - These classes handle the loading of PNG images into the game. It enables pixel-by-pixel rendering of these images on the screen using the Lanterna library. 
This functionality is applied to various game elements, including the player character, tiles, 
walls, any object that's visible and even NPC's.

## GENERAL UML
<p >
  <img src="UML/last_UML_Blindfolded.png" style = "width = 100%;" alt="General_UML"/>
</p>

## DESIGN
### Code Stucture:
#### Problem in context 
The game deals with multiple different elements and classes with different purposes, different behaviour
and different appearence. It also has different gamestates as discussed in the list of features. 
As a way to keep all of this organized, easier to understand, and modify, two patterns were implemented.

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

**Note that:** The **State Pattern** was used again multiple times in the management of the Player's and NPC's States, which not only made the spriteloading process
so much easier by associating sprites directly to specific states and directions, but was also essencial in the movement manipulation of the NPC's and even the player
in their respective controllers.

#### Consequences
The State Pattern provides a clear and organized way of handling the game’s different states . 
The behavior of the game changes as the state changes, and each state is encapsulated in its own class, resulting 
in cleaner, more modular code where each state has its own responsibilities.
---
### Game Flow
#### Problem in Context 
In a game, the flow of the game’s execution often involves continuously updating the game state, processing user input,
and rendering visual updates to the screen. Managing these operations in a structured and efficient way is crucial, 
especially when it comes to ensuring smooth gameplay and responsiveness.

#### The pattern - Game Loop Pattern
The **Game Loop** Pattern handles the continuous flow of the game by executing a set of tasks in a loop.
The pattern ensures that the game maintains a consistent update-render cycle, where the game’s 
logic is updated in one cycle (logic and state updates), and the game’s display is updated in another (rendering).

This loop generally involves three main stages:
- **Input Handling**: Captures user input (keyboard, mouse, gamepad, etc.).
- **Game Logic Update**: Updates the game state based on input and other game mechanics.
- **Rendering**: Redraws the game world based on the new game state, updating the visual display.

#### Implementation

<p >
  <img src= "UML/game_loop.png" style=" width = 30%;" alt="Game_loop"/>
</p>

#### Consequence
The game loop ensures that input (like movement and item collection) is processed continuously.
This means that the player receives immediate feedback based on their actions, leading to a smooth and interactive experice!
---
### Loading Sprites
#### Problem in context 
When designing applications that use graphics or sprites (like in our game), a common 
problem arises: repeatedly loading the same sprite or resource from disk for use in multiple parts of the application. This is inefficient both in terms of time and memory

#### The Pattern - Flyweight Pattern
The Flyweight Pattern is a structural design pattern that allows sharing of objects to minimize memory
usage and computational overhead. It is particularly useful when working with a large number of similar objects.

Essencially, instead of creating multiple instances of identical objects, a shared pool is maintained to reuse them.
This pattern is ideal when:
- There are many instances of similar objects.
- The cost of creating new instances is high.
- Objects can be reused in different contexts.

All of the above fit the criteria for our game, set in a house where different rooms share the sprites for walls, ground, and other elements.

#### Implementation
In the code, the Flyweight Factory is actually the class 'SpriteLoader':
- It acts as a factory and cache for Sprite objects. 
- Ensures that every Sprite object is only loaded once and reused thereafter.

And class 'Sprite' is the Flyweight:
- Represents the intrinsic shared state (the loaded image).
- Contains methods for drawing and accessing the resource.

<p >
  <img src= "UML/flyweight.png" style=" width = 30%;" alt="Game_loop"/>
</p>

#### Consequences
As a consequence of the use of this pattern, we were able to reduce memory usage and improve performance, since the same sprite 
object is reused, reducing memory overhead and redudant disk I/O operations. On top of that, the SpriteLoader acts as a single point of control for managing resources.
---
### Managing objects 
#### Problem in Context

When developing software systems with diverse object types (e.g., game objects), you often face the challenge of centralizing and abstracting
the instantiation logic. This is especially important when:
- Object creation involves additional logic or parameters.
- Scalability is required to support the creation of new object types without significant changes to existing code.
Here, the game involves multiple interactable elements, each requiring different behaviors and initialization. 

#### The pattern - Factory Method Pattern

The Factory Method Pattern is a creational design pattern that provides a centralized way to create objects, encapsulating the creation 
logic and decoupling the client code from the specific classes. In our code, the ObjectFactory class serves as the factory to produce instances
of various subclasses based on a given type (char type). Then each type corresponds to a specific subclass (Key, Shovel, Vaccum, etc.).
Finally, a switch statement is used to determine which concrete object to create, delegating the actual creation process to the factory.

#### Implementation
The implementation consists of:
- **Interface (GameObject):** Defines the common behaviors (getInfo, setInfo, interact, etc.) that all concrete game objects must implement. It acts as an
abstraction layer, allowing the factory to return GameObject instances without exposing their specific types.
- **Factory Class (ObjectFactory):** Provides a static createObject method to instantiate game objects and uses a switch statement to determine the appropriate type of object based on the input parameter type.
- **Concrete classes:** And finaly, the concrete classes that implemet GameObject interface and define specific behavior, like Keys, for e.g.

#### Problem in Context
In a game where scenes change frequently and new objects are introduced for interaction, it’s crucial to have a well-designed system to manage instance creation. Without proper control, multiple instances of the same resource or component could be created, leading to inconsistencies or inefficiencies. Ensuring that only one instance of a resource or component is active at any time is key to solving this problem.

#### Consequence
Adopting the Abstract Factory pattern for object management provides several advantages:
like flexibility and modularity, easier Maintenance, etc.
Overall, when using the Abstract Factory pattern, the inventory system gains the flexibility to 
adapt to changing game requirements while maintaining a clear and maintainable structure.

## REFLECTION ON SOLID PRINCIPLES
The design and implementation of this game showcase adherence to several SOLID principles, which contribute
to the maintainability and flexibility of the system. 

The **Single Responsibility Principle (S)** is evident
in the separation of concerns achieved through the MVC architectural pattern. Each class has a focused 
responsibility, such as data handling in Model classes, logic processing in Controllers, and visual 
representation in Viewers. However, certain classes like WinstonController and Room may have strayed from 
this principle due to their length and overlapping responsibilities, potentially indicating opportunities 
for refactoring.

The **Open/Closed Principle (O)** is applied through the use of patterns like the Factory Method and 
State patterns. These patterns allow the addition of new objects, game states, or behaviors without 
modifying existing code, ensuring the system is open to extension but closed to modification. 
Similarly, the **Liskov Substitution Principle (L)** is maintained through the use of interfaces like
GameObject, ensuring that any subclass can be used interchangeably with the base class without breaking 
the system's functionality.

The **Interface Segregation Principle (I)** is indirectly addressed through abstraction and encapsulation
in the game's modular design. While some larger classes may inadvertently violate this principle by trying
to handle too many responsibilities, the design generally avoids bloated interfaces. 

Lastly, the **Dependency
Inversion Principle (D)** is supported by relying on abstractions rather than concrete implementations, 
as seen in the use of interfaces like GameObject and factories like ObjectFactory, which decouple the 
instantiation logic from the client code. 

Overall, we believe the game's architecture reflects a thoughtful application of SOLID principles, 
though some areas could benefit from additional refinement.

## KNOWN CODE SMELLS
We recognize that some of our classes and methods have become quite lengthy, particularly
in classes like WinstonController and Room, where numerous features overlap and need to be addressed.
This has led to the creation of unnecessarily long classes.

Additionally, some of our classes could be considered "lazy," as we kept them for convenience
until the end. These classes could benefit from refactoring to improve clarity and maintainability.

## TESTING
Unit Testing for the testable sections of our code (Model, View, Controller, States, GUI, Sound)
Mocks have been used in conjunction with Unit Tests
Mutation Testing using Pitest
<p >
    <img src="Testing/pitest.png" alt=""/>
  </p>
<p >
    <img src="Testing/coverage.png" alt=""/>
  </p>


 
