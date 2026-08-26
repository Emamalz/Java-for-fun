import java.util.concurrent.ConcurrentLinkedQueue;

public class RoyalManchesterHospitalSystem {

    static ConcurrentLinkedQueue<Patient> paediatricQueue = new ConcurrentLinkedQueue<>();
    static ConcurrentLinkedQueue<Patient> surgeryQueue = new ConcurrentLinkedQueue<>();
    static ConcurrentLinkedQueue<Patient> cardiologyQueue = new ConcurrentLinkedQueue<>();

    static volatile boolean dayShift = true;

    public static void main(String[] args) {

        startPatientArrivals();
        startShiftManager();

        Consultant d1 = new Consultant(1, "Paediatric");
        Consultant d2 = new Consultant(2, "Surgery");
        Consultant d3 = new Consultant(3, "Cardiology");

        Consultant n1 = new Consultant(4, "Paediatric");
        Consultant n2 = new Consultant(5, "Surgery");
        Consultant n3 = new Consultant(6, "Cardiology");

        d1.start();
        d2.start();
        d3.start();

        n1.start();
        n2.start();
        n3.start();
    }

    static void startPatientArrivals() {
        new Thread(() -> {
            int id = 1;
            while (true) {
                Patient p = new Patient("Patient-" + id++);
                if (p.speciality.equals("Paediatric")) {
                    paediatricQueue.add(p);
                } else if (p.speciality.equals("Surgery")) {
                    surgeryQueue.add(p);
                } else {
                    cardiologyQueue.add(p);
                }
                try {
                    Thread.sleep(400 + (int)(Math.random() * 600));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }     }
        }).start();

    }

    static void startShiftManager() {
        new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(12000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                if (dayShift) {
                    dayShift = false;
                } else {
                    dayShift = true;
                }

                System.out.println(
                        "\nShift change: " +
                                (dayShift ? "Day" : "Night") +
                                " shift\n"
                );
            }
        }).start();
    }

    static class Consultant extends Thread {

        int id;
        String speciality;

        Consultant(int id, String speciality) {
            this.id = id;
            this.speciality = speciality;
        }

        public void run() {
            while (true) {

                boolean active =
                        (dayShift && id <= 3) ||
                                (!dayShift && id > 3);

                if (active) {
                    Patient p = getQueue().poll();
                    if (p != null) {
                        System.out.println(speciality + " consultant " + id + " treating " + p.name);
                        try {
                            Thread.sleep(1500 + (int)(Math.random() * 1500));
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                        System.out.println(speciality + " consultant " + id + " finished " + p.name);
                    } else {
                        try {
                            Thread.sleep(200);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } else {
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        ConcurrentLinkedQueue<Patient> getQueue() {
            if (speciality.equals("Paediatric")) return paediatricQueue;
            if (speciality.equals("Surgery")) return surgeryQueue;
            return cardiologyQueue;
        }
    }

    static class Patient {

        String name;
        String speciality;

        Patient(String name) {
            this.name = name;
            int r = (int)(Math.random() * 3);
            if (r == 0) speciality = "Paediatric";
            else if (r == 1) speciality = "Surgery";
            else speciality = "Cardiology";
        }
    }
}
