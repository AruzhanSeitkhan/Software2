interface Ticket {
    void printDetails(); }
interface BoardingPass {
    void printPass(); }

class BusTicket implements Ticket {
    public void printDetails() {
        System.out.println("Bus Ticket 🚌"); }
}
class BusPass implements BoardingPass {
    public void printPass() {
        System.out.println("Bus Boarding Pass 🚌"); }
}

class TrainTicket implements Ticket {
    public void printDetails() {
        System.out.println("Train Ticket 🚆"); }
}
class TrainPass implements BoardingPass {
    public void printPass() {
        System.out.println("Train Boarding Pass 🚆"); }
}

class PlaneTicket implements Ticket {
    public void printDetails() {
        System.out.println("Plane Ticket ✈️"); }
}
class PlanePass implements BoardingPass {
    public void printPass() {
        System.out.println("Plane Boarding Pass ✈️"); }
}

interface TravelFactory {
    Ticket createTicket();
    BoardingPass createPass();
}

class BusFactory implements TravelFactory {
    public Ticket createTicket() { return new BusTicket(); }
    public BoardingPass createPass() { return new BusPass(); }
}

class TrainFactory implements TravelFactory {
    public Ticket createTicket() { return new TrainTicket(); }
    public BoardingPass createPass() { return new TrainPass(); }
}

class PlaneFactory implements TravelFactory {
    public Ticket createTicket() { return new PlaneTicket(); }
    public BoardingPass createPass() { return new PlanePass(); }
}

public class AbstractFactoryTicket {
    public static void main(String[] args) {
        TravelFactory factory = new BusFactory();

        Ticket ticket = factory.createTicket();
        BoardingPass pass = factory.createPass();

        ticket.printDetails();
        pass.printPass();
    }
}
