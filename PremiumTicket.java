// child class for premium tickets
public class PremiumTicket extends Ticket {
    // sets the name to premium
    public PremiumTicket() {
        super("Premium");
    }

    // multiplies tickets by 80 pesos
    @Override
    public int calculate(int units) {
        return units * 80;
    }
}
