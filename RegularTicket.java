// child class for regular tickets
public class RegularTicket extends Ticket {
    // sets the name to regular
    public RegularTicket() {
        super("Regular");
    }

    // multiplies tickets by 50 pesos
    @Override
    public int calculate(int units) {
        return units * 50;
    }
}
