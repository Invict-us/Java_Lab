class BusReservation {
    boolean seatBooked = false;

    void reserveWithoutSync(String customer) {
        if (!seatBooked) {
            System.out.println(customer + " is booking the seat...");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
            seatBooked = true;
            System.out.println(customer + " booked the seat");
        } else {
            System.out.println(customer + ": Seat already booked");
        }
    }

    synchronized void reserveWithSync(String customer) {
        if (!seatBooked) {
            seatBooked = true;
            System.out.println(customer + " booked the seat");
        } else {
            System.out.println(customer + ": Seat already booked");
        }
    }
}

class Main {
    public static void main(String[] args) throws InterruptedException {

        System.out.println("WITHOUT SYNCHRONIZATION");

        BusReservation b1 = new BusReservation();

        Thread t1 = new Thread(() ->
            b1.reserveWithoutSync("Customer 1"));

        Thread t2 = new Thread(() ->
            b1.reserveWithoutSync("Customer 2"));

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation b2 = new BusReservation();

        Thread t3 = new Thread(() ->
            b2.reserveWithSync("Customer 1"));

        Thread t4 = new Thread(() ->
            b2.reserveWithSync("Customer 2"));

        t3.start();
        t4.start();

        t3.join();
        t4.join();
    }
}
