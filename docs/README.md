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


#### Problem in Context

In a game where scenes change frequently and new objects are introduced for interaction, it’s crucial to have a well-designed system to manage instance creation. Without proper control, multiple instances of the same resource or component could be created, leading to inconsistencies or inefficiencies. Ensuring that only one instance of a resource or component is active at any time is key to solving this problem.

#### The Pattern

The solution consists in using the Singleton pattern, commonly used to ensure a class has only one instance and provides global access to it. It's useful for managing shared resources,like a configuration manager, where multiple instances would lead to inconsistency or resource conflicts. The pattern typically involves a private static instance and a public static method to access it, ensuring that only one instance is created.
A typical implementation involves:
- A private static variable to hold the unique instance.
- A public static method to provide access to that instance, ensuring  it's only created once.

#### Consequences

Using the Singleton pattern ensures a single, consistent instance of a class, making it ideal for managing shared resources. However, it can introduce global state, complicating testing and debugging. Overuse of Singleton can lead to tightly coupled code, reducing flexibility. It may also become a bottleneck, affecting performance in large systems. Additionally, it creates a single point of failure, which can impact system reliability.

#### Implementation

<p >
  <img src= "UML/Singleton.png" style="width: 35%; height: auto;" alt="Singleton"/>
</p>


#### Problem in Context

In a game where the player explores a house and picks up objects, the game’s state changes based on the objects the player picks up and interacts with. The game involves different rooms, and each room contains various objects that the player can pick up, examine, or use. The state of the game should reflect the player’s actions and which objects are in the player's inventory.

#### The pattern

The solution involves implementing the State Pattern to manage different game states such as exploring rooms, picking up objects, examining them, and interacting with the inventory. Each state encapsulates the logic for specific player actions. The game context transitions between these states based on player input. When the player interacts with objects or views their inventory, the current state changes accordingly, enabling smooth gameplay progression and state management. This approach ensures scalability and maintainability.

#### Consequence

Implementing the State Pattern improves maintainability and extensibility by organizing behavior into distinct state classes, making it easier to add new states without modifying existing code. It also enhances code readability by clearly separating state-specific logic.
Nevertheless, it introduces complexity and an increase in the number of classes, which can make the code harder to navigate. Managing state transitions can become challenging, leading to potential bugs and difficulties in debugging. Additionally, the pattern may incur performance overhead due to extra memory usage and object management, which might not be ideal for simpler applications.

#### Implementation

<p >
  <img src= "UML/State.png" alt="State"/>
</p>


#### Problem in Context

In a video game, the player is in a house and needs to collect two items: a key and a flashlight. These items are located in the Living Room. The Bedroom Door is locked at the start. Once both the key and flashlight are collected, the Bedroom Door will unlock.

#### The pattern

The game loop handles player movement and interactions, constantly checking for input. When the player presses the interact key near an item, it is added to their inventory. The game logic checks if both items have been collected, and if so, updates the state of the Bedroom Door to unlocked. The loop also continuously updates the game world, rendering the player, items, and the door. It ensures that the player's progress is reflected in real-time. Once the door is unlocked, the player can proceed to the next area, ending the loop.

#### Consequence

The game loop ensures that input (like movement and item collection) is processed continuously. This means that the player receives immediate feedback based on their actions, leading to a smooth and interactive experience. However, since the loop runs repeatedly and checks for input and updates, performance could become a concern.

#### Implementation

<p >
  <img src= "UML/Game_loop.png" alt="Game_loop"/>
</p>


#### Problem in Context

You are developing a cross-platform application that requires different types of UI elements (buttons, menus, and dialogs). Each platform should have its own specific design for these UI elements. The goal is to allow the creation of these platform-specific UI elements without tightly coupling the client code to the underlying platform-specific classes. The client should be able to easily switch between platform designs without changing the code that uses the UI elements.

#### The pattern

To solve this problem, we can implement the Abstract Factory pattern, which allows us to create related objects without specifying their concrete classes. You would create a separate factory for each platform that implements this interface.. Each factory would generate platform-specific versions of the UI components. The client can then interact with these factories to create the necessary components.

#### Consequence

This pattern ensures that related products across the platform are consistent. Adding a new family of products does not require changes to the client code which promotes easier maintenance and extensibility. On the other hand, it is very difficult to add new product types across the existing families.

#### Implementation

<p >
  <img src= "UML/abstract_factory.png" style="width: 35%; height: auto;" alt="abastract_factory"/>
</p>


#### Problem in context

In a game, players need to locate a hidden house on a vast map, but the random placement of the house makes it difficult to find. Without clear guidance, players often wander aimlessly, leading to frustration and reducing the overall enjoyment of the game. The lack of direction results in wasted time and disengagement from the experience.

#### The pattern

Use the Observer Pattern to dynamically update environmental clues. The hidden house acts as the subject, and various environmental elements (e.g., glowing arrows) act as observers. As the player moves closer to the house, the house notifies its observers to change their state.

#### Consequence

The Observer Pattern offers clear benefits for guiding players in the 2D game. It allows environmental clues to dynamically respond to the player's proximity to the hidden house, creating a seamless and engaging experience. Its modular design makes it easy to add or change clues without affecting the core system. That said, it adds some complexity, requiring careful implementation to avoid potential performance issues.

#### Implementation

<p >
  <img src= "UML/observer.png" alt="observer"/>
</p>


## TESTING

