package modul9_tutorial;

public class Cat implements Animal, Pet {
    private String name;

    public Cat(String name) {
        this.name = name;
    }

    @Override
    public void eat() {
        System.out.println(name + " is eating fish.");
    }

    @Override
    public void sleep() {
        System.out.println(name + " is sleeping on the sofa.");
    }

    @Override
    public void play() {
        System.out.println(name + " is playing with a ball.");
    }

    @Override
    public void beFriendly() {
        System.out.println(name + " is purring happily.");
    }
}
