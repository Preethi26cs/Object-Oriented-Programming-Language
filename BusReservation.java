
class BusReservation {
    int seats = 1;

    void bookSeat(String name) {
        if (seats > 0) {
            System.out.println(name + " is booking seat...");
            try {
                Thread.sleep(100);
            } catch (Exception e) {}
            seats--;
            System.out.println(name + " booked successfully!");
        } else {
            System.out.println(name + " seat not available");
        }
    }

    synchronized void bookSeatSync(String name) {
        if (seats > 0) {
            System.out.println(name + " booked seat safely!");
            seats--;
        } else {
            System.out.println(name + " seat not available");
        }
    }
}

class BusDemo {
    public static void main(String[] args) {
        BusReservation b = new BusReservation();

        Thread t1 = new Thread(() -> b.bookSeat("Customer 1"));
        Thread t2 = new Thread(() -> b.bookSeat("Customer 2"));

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (Exception e) {}

        System.out.println("\nUsing Synchronization:");

        b.seats = 1;

        Thread t3 = new Thread(() -> b.bookSeatSync("Customer 1"));
        Thread t4 = new Thread(() -> b.bookSeatSync("Customer 2"));

        t3.start();
        t4.start();
    }
}
