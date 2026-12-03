# School Event Ticket Cost

This is our Java Swing app for **Problem 2: School Event Ticket Cost**. You type in how many tickets you want (1 to 100), and it shows the total for both **Regular (PHP 50)** and **Premium (PHP 80)** tickets, plus saves/loads the result in `ticket_result.txt`.

## What's in here

- `Ticket.java` - Abstract base class with `name`, `getName()`, `calculate(int units)`, and overloaded `describe()` / `describe(int units)` methods.
- `RegularTicket.java` - Subclass for regular tickets (`units * 50`).
- `PremiumTicket.java` - Subclass for premium tickets (`units * 80`).
- `Main.java` - Builds the Swing window (`JFrame` with `GridLayout`), validates the input (`1` to `100`, whole numbers only), and reads/writes `ticket_result.txt`.

## OOP concepts covered

- **Encapsulation**: `name` is `private` in `Ticket`, set in the constructor, and accessed with `getName()`.
- **Abstraction**: `Ticket` is `abstract` with an abstract `calculate(int units)` method.
- **Inheritance**: `RegularTicket` and `PremiumTicket` extend `Ticket` and call `super(...)`.
- **Polymorphism**: `Main` stores both as `Ticket` variables (`regularTicket` and `premiumTicket`) and calls `calculate(units)` on each.
- **Method overloading**: `Ticket` has both `describe()` and `describe(int units)`.

## How to run it

Make sure you have **Java 11 or newer** installed, then open a terminal in the project folder and run:

```bash
javac Ticket.java RegularTicket.java PremiumTicket.java Main.java
java Main
```

Quick test: entering `2` should show `Regular: PHP 100` and `Premium: PHP 160`, and save:

```text
Tickets: 2 | Regular: PHP 100 | Premium: PHP 160
```

---

## Partner Setup Guide (How to Copy This Setup)

If you want to run this on your own laptop or have an AI tool help you edit/match this setup, here's all you need:

### 1. Grab the repo
Make sure you have **Git** and **JDK 11+** installed, then run:

```bash
git clone https://github.com/KZL1ne/school-event-ticket-cost.git
cd school-event-ticket-cost
javac *.java
java Main
```

No Maven, no Gradle, no extra libraries—everything is just plain `.java` files in the root folder (default package).

### 2. If you're using an AI assistant
If you're having an AI help you with your part or build a matching project, just copy-paste this into your AI chat so it doesn't add weird dependencies or break the structure:

> Use plain Java 11+ with Swing (`javax.swing.*`) and `java.nio.file.Files` (`Path.of`, `Files.writeString`, `Files.readString`). Put all `.java` files directly in the project root with no `package` declarations and no Maven/Gradle setup. Follow the structure in this repo (`Ticket.java`, `RegularTicket.java`, `PremiumTicket.java`, `Main.java`), compile with `javac *.java`, and run with `java Main`. Ignore `*.class` and `ticket_result.txt` in `.gitignore`.
