// abstract parent class for all ticket types
public abstract class Ticket {
    // stores the name of the ticket type
    private String name;

    // sets the ticket name when created
    public Ticket(String name) {
        this.name = name;
    }

    // gives the ticket name
    public String getName() {
        return name;
    }

    // calculates total cost, child classes must write this
    public abstract int calculate(int units);

    // returns just the ticket name (overloading example 1)
    public String describe() {
        return name;
    }

    // returns ticket name with total cost (overloading example 2)
    public String describe(int units) {
        return name + ": PHP " + calculate(units);
    }
}
