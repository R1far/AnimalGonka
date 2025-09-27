
class AnimalThread extends Thread {
    private String name;
    private static int finishPosition = 0;

    public AnimalThread(String name, int priority) {
        this.name = name;
        this.setName(name);
        this.setPriority(priority);
    }

    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println(name + " пробежал " + (i + 1) + " метров");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                return;
            }
        }

        synchronized (AnimalThread.class) {
            finishPosition++;
            if (finishPosition == 1) {
                System.out.println(name + " финишировал ПЕРВЫМ!");
            } else {
                System.out.println(name + " финишировал вторым");
            }
        }
    }

    public static void resetRace() {
        finishPosition = 0;
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("ГОНКА 1: Стандартные приоритеты");

        AnimalThread.resetRace();
        AnimalThread rabbit = new AnimalThread("Кролик", Thread.MAX_PRIORITY);
        AnimalThread turtle = new AnimalThread("Черепаха", Thread.MIN_PRIORITY);

        rabbit.start();
        turtle.start();

        rabbit.join();
        turtle.join();

        System.out.println("\nГОНКА 2: Динамические приоритеты");

        AnimalThread.resetRace();
        AnimalThread rabbit2 = new AnimalThread("Кролик", Thread.MIN_PRIORITY);
        AnimalThread turtle2 = new AnimalThread("Черепаха", Thread.MAX_PRIORITY);

        rabbit2.start();
        turtle2.start();

        Thread.sleep(500);
        System.out.println("\nМеняем приоритеты!");
        rabbit2.setPriority(Thread.MAX_PRIORITY);
        turtle2.setPriority(Thread.MIN_PRIORITY);

        rabbit2.join();
        turtle2.join();
    }
}