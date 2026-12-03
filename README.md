# School Event Ticket Cost

Java Swing application for **Problem 2: School Event Ticket Cost**. It compares regular (`PHP 50`) and premium (`PHP 80`) ticket totals for 1 to 100 whole tickets, displays both totals separately, and saves/reads the summary line in `ticket_result.txt`.

## Files

- `Ticket.java` — abstract parent class with `private String name`, `getName()`, `abstract int calculate(int units)`, and overloaded `describe()` / `describe(int units)`.
- `RegularTicket.java` — extends `Ticket`, multiplies `units * 50`.
- `PremiumTicket.java` — extends `Ticket`, multiplies `units * 80`.
- `Main.java` — Swing form (`JFrame`, `GridLayout`, `JLabel`, `JTextField`, two `JButton`s), input validation (`NumberFormatException` and `1..100` range check), and `Files.writeString` / `Files.readString` (`IOException` handling).

## OOP Concepts Used

- **Encapsulation**: `name` is `private` in `Ticket`, initialized in the constructor, and read via `getName()`.
- **Abstraction**: `Ticket` is `abstract` and declares `abstract int calculate(int units)`.
- **Inheritance**: `RegularTicket` and `PremiumTicket` extend `Ticket` and call `super(...)`.
- **Polymorphism**: `Main` holds both objects in `Ticket`-typed variables (`regularTicket` and `premiumTicket`) and calls `calculate(units)` on each, returning different totals for the same input.
- **Overloading**: `Ticket` defines `describe()` (returns name) and `describe(int units)` (returns name with calculated total).

## How to Compile and Run

Requires Java 11 or newer:

```bash
javac Ticket.java RegularTicket.java PremiumTicket.java Main.java
java Main
```

## Sample Check

- Input: `2`
- Output: `Regular: PHP 100` and `Premium: PHP 160`
- Saved line in `ticket_result.txt`: `Tickets: 2 | Regular: PHP 100 | Premium: PHP 160`
