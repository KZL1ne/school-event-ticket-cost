# School Event Ticket Cost

**Problem 2: School Event Ticket Cost**. Enter ticket amt (1-100), and it shows the total for both **Regular (PHP 50)** and **Premium (PHP 80)** tickets, then saves it to `ticket_result.txt`.

## What's in here

- `Ticket.java` - Abstract base class with `name`, `getName()`, `calculate(int units)`, and overloaded (by setting one of the data to have default value) `describe()` / `describe(int units)`.
- `RegularTicket.java` - Subclass for regular tickets (`units * 50`).
- `PremiumTicket.java` - Subclass for premium tickets (`units * 80`).
- `Main.java` - builds (`JFrame` with `GridLayout`), validates the input (`1` to `100`, whole numbers only), and reads or writes `ticket_result.txt`.

## OOP concepts covered

- **Encapsulation**: `name` is `private` in `Ticket`, set in the constructor, and accessed with `getName()`.
- **Abstraction**: `Ticket` is `abstract` with an abstract `calculate(int units)` method.
- **Inheritance**: `RegularTicket` and `PremiumTicket` extend `Ticket` and call `super(...)`.
- **Polymorphism**: `Main` stores both as `Ticket` variables (`regularTicket` and `premiumTicket`) and calls `calculate(units)` on each.
- **Method overloading**: `Ticket` has both `describe()` and `describe(int units)`.

## How to run it

Make sure to have java installed. Either copy paste all files with the same file name OR have an AI pull this entire repo OR paste this in your terminal or sum.

```bash
javac Ticket.java RegularTicket.java PremiumTicket.java Main.java
java Main
```

Quick test: entering `2` should show `Regular: PHP 100` and `Premium: PHP 160`, and save:

```text
Tickets: 2 | Regular: PHP 100 | Premium: PHP 160
```

---
