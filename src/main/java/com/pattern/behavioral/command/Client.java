package com.pattern.behavioral.command;

public class Client {

  /*🎯 What is the Command Pattern?

The Command Pattern is used to encapsulate a request (an action) as an object.
This allows you to parameterize methods with commands, queue commands, and support undo/redo operations.

👉 Think of it as a way to separate the object that invokes an action from the object that performs the action.

🔑 Key Components

Command (Interface/Abstract class)

Declares a method for executing the command (e.g., execute()).

ConcreteCommand

Implements the command interface.

Defines a binding between a Receiver (the actual worker) and an action.

Receiver

The object that actually performs the work.

Invoker

The object that asks the command to execute.

Client

Creates the command and sets the receiver.

🔑 Design

Command interface → must have execute() and undo().

ConcreteCommand → defines a specific action (e.g., InsertText, DeleteText).

Receiver → TextDocument (the editor where text is modified).

Invoker → Editor/Invoker that executes commands and stores history for undo/redo.

Client → User triggers commands (typing, deleting, etc.).
*/
  public static void main(String[] args) {
    TextDocument textDocument = new TextDocument();
    Editor editor = new Editor();

    Command insertCommand = new InsertCommand(textDocument, "Hello ");
    editor.executeCommand(insertCommand);

    System.out.println("Content : " + textDocument.getContent());

    editor.executeCommand(new InsertCommand(textDocument, "World "));

    System.out.println("Content : " + textDocument.getContent());

    editor.undo();

    System.out.println("Content After Undo : " + textDocument.getContent());

    editor.redo();

    System.out.println("Content After Redo : " + textDocument.getContent());

    editor.executeCommand(new DeleteCommand(textDocument, 6));

    System.out.println("Content After Delete : " + textDocument.getContent());
  }

}
