# Klondike Solitaire

This project is a model, controller, and textual view for a game of Klondike Solitaire.

The code is split into 3 distict parts, view, model, and controller.

## Controller

The controller takes in a `Readable` and `Appendable` object (can create from `System.in` and `System.out`)
for inputs and outputs. We use the command pattern and have many different command objects in the 
`klondike.controller.commands` package, which correspond to different moves the player can make. 
The valid moves are specified in the documentation for the `KlondikeTextualController` class.

## Model

The model package is split into 2 different subpackages. 

The `klondike.model.whitehead` package contains a model for the whitehead variant of solitaire, 
as well as a factory class to create a specified solitaire model.

The `klondike.model.klondike` package contains a model for the klondike version of solitaire, and 
the following classes/interfaced used in the game logic.

+ `Card` represents a playing card for a game, and is implemented with the `StandardPlayingCard` class
+ `ColoredCard` extends the `Card` interface and exposes the color of the card, defined by the `CardColor` enum
+ `CardStack` represents a stack of cards and is used to store the different cascade piles, foundation piles, and
  decks in the model, this is implemented with the `StandardCardStack` class

## View

The view package contains a textual view, which can output the state of a game to a given `Appendable`.

## Testing

The test directory contains 97 JUnit unit tests for the view model and controller.

## Main 

To play a game, the user can call the main method in the `Klondike` class. Command line arguments are 
documented in the class's documentation.