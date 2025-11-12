package modul9_tutorial2;

public class MainApp extends Vehicle implements Startable, Stoppable {

    public MainApp(String name) {
        super(name);
    }

    @Override
    public void start() {
        System.out.println(getName() + " is starting.");
    }

    @Override
    public void stop() {
        System.out.println(getName() + " is stopping.");
    }

    public static void main(String[] args) {
        MainApp car = new MainApp("Honda Civic");
        car.display();
        car.start();
        car.stop();
    }
}
