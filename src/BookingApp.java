import java.util.Objects;

class Customer {
    private final String name;
    private final String phone;

    public Customer(String name, String phone) {
        if (phone == null || phone.length() != 10) {
            throw new IllegalArgumentException("Phone must have 10 digits");
        }
        this.name = name;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer other)) return false;
        return phone.equals(other.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(phone);
    }
}

abstract class Ticket {
    private final int seatNumber;
    private final Customer customer;

    public Ticket(int seatNumber, Customer customer) {
        this.seatNumber = seatNumber;
        this.customer = customer;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public abstract double price();
    public abstract String type();

    @Override
    public String toString() {
        return "Seat " + seatNumber + " | " + type() + " | Rs " + price() + " | " + customer.getName();
    }
}

class RegularTicket extends Ticket {
    public RegularTicket(int seatNumber, Customer customer) {
        super(seatNumber, customer);
    }

    @Override
    public String type() {
        return "Regular";
    }

    @Override
    public double price() {
        return 150.0;
    }
}

class PremiumTicket extends Ticket {
    public PremiumTicket(int seatNumber, Customer customer) {
        super(seatNumber, customer);
    }

    @Override
    public String type() {
        return "Premium";
    }

    @Override
    public double price() {
        return 250.0;
    }
}

class ReclinerTicket extends Ticket {
    public ReclinerTicket(int seatNumber, Customer customer) {
        super(seatNumber, customer);
    }

    @Override
    public String type() {
        return "Recliner";
    }

    @Override
    public double price() {
        return 400.0;
    }
}

interface Discountable {
    double discountPercent();

    default double applyDiscount(double price) {
        return price - (price * discountPercent() / 100.0);
    }
}

class StudentTicket extends RegularTicket implements Discountable {
    public StudentTicket(int seatNumber, Customer customer) {
        super(seatNumber, customer);
    }

    @Override
    public String type() {
        return "Student";
    }

    @Override
    public double discountPercent() {
        return 20.0;
    }

    @Override
    public double price() {
        return applyDiscount(super.price());
    }
}

class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class InvalidSeatException extends RuntimeException {
    public InvalidSeatException(String message) {
        super(message);
    }
}

class Show {
    private final String name;
    private final Ticket[] seats = new Ticket[10];

    public Show(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void book(Ticket t) throws SeatAlreadyBookedException {
        int seatNum = t.getSeatNumber();
        if (seatNum < 1 || seatNum > seats.length) {
            throw new InvalidSeatException("Seat " + seatNum + " does not exist");
        }
        int index = seatNum - 1;
        if (seats[index] != null) {
            throw new SeatAlreadyBookedException("Seat " + seatNum + " is already booked");
        }
        seats[index] = t;
        System.out.println("Booked: " + t);
    }

    public int availableSeats() {
        int count = 0;
        for (Ticket seat : seats) {
            if (seat == null) count++;
        }
        return count;
    }

    public double totalCollection() {
        double total = 0.0;
        for (Ticket seat : seats) {
            if (seat != null) total += seat.price();
        }
        return total;
    }

    public int ticketsFor(Customer c) {
        int count = 0;
        for (Ticket seat : seats) {
            if (seat != null && seat.getCustomer().equals(c)) {
                count++;
            }
        }
        return count;
    }
}

public class BookingApp {
    static void tryBooking(Show show, Ticket t) {
        try {
            show.book(t);
        } catch (SeatAlreadyBookedException | InvalidSeatException e) {
            System.out.println("Booking failed: " + e.getMessage());
        } finally {
            System.out.println("Seats left: " + show.availableSeats());
        }
    }

    public static void main(String[] args) {
        Customer asha = new Customer("Asha", "9876500001");
        Customer ashaAgain = new Customer("Asha", "9876500001");
        Customer ravi = new Customer("Ravi", "9876500002");
        Customer meena = new Customer("Meena", "9876500003");

        System.out.println("asha == ashaAgain: " + (asha == ashaAgain));
        System.out.println("asha.equals(ashaAgain): " + asha.equals(ashaAgain));

        Show show = new Show("Night Show");
        tryBooking(show, new RegularTicket(1, ravi));
        tryBooking(show, new PremiumTicket(2, asha));
        tryBooking(show, new ReclinerTicket(3, ashaAgain));
        tryBooking(show, new StudentTicket(4, meena));
        tryBooking(show, new PremiumTicket(2, meena));
        tryBooking(show, new RegularTicket(15, ravi));

        System.out.println("Total collection: Rs " + show.totalCollection());
        System.out.println("Asha's tickets: " + show.ticketsFor(new Customer("Asha", "9876500001")));

        try {
            new Customer("Ravi", "12345");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid customer: " + e.getMessage());
        }
    }
}