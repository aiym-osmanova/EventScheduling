# EventScheduling

A simple Java project for **Assignment 1** (Object-Oriented Programming).
Subject area: **Event Scheduling System**.

## Classes

- **Event**: title, date, time, maximum number of participants, organizer, list of participants.
  Methods: `addParticipant`, `isFull`, `sameTimeAs`, `printParticipants`, `toString`.
- **Participant**: name and age (the setter checks that age is not negative).
- **Organizer**: name and email.

Each class has private attributes, a constructor, getters and setters.

## What the program does

The `Main` class creates organizers, participants and events, adds participants to events, prints the objects to the console and compares them (by time, by organizer and by number of participants).

## How to run

Open the project in IntelliJ IDEA and run the `main` method in `Main.java`.
