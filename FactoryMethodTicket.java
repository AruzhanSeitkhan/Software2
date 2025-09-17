interface TicketFM {
    void printDetails();
}
class BusTicketFM implements Ticket {
    public void printDetails() {
        System.out.println("Bus Ticket 🚌");
    }
}
class TrainTicketFM implements Ticket {
    public void printDetails() {
        System.out.println("Train Ticket 🚆");
    }
}
class PlaneTicketFM implements Ticket {
    public void printDetails() {
        System.out.println("Plane Ticket ✈️");
    }
}
abstract class TicketFactory {
    public abstract Ticket createTicket();
}
class BusTicketFactory extends TicketFactory {
    public Ticket createTicket() {
        return new BusTicket();
    }
}
class TrainTicketFactory extends TicketFactory {
    public Ticket createTicket() {
        return new TrainTicket();
    }
}
class PlaneTicketFactory extends TicketFactory {
    public Ticket createTicket() {
        return new PlaneTicket();
    }
}
public class FactoryMethodTicket {
    public static void main(String[] args) {
        TicketFactory bus = new BusTicketFactory();
        bus.createTicket().printDetails();

        TicketFactory train = new TrainTicketFactory();
        train.createTicket().printDetails();

        TicketFactory plane = new PlaneTicketFactory();
        plane.createTicket().printDetails();
    }
}
