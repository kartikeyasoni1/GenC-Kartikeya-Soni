public class Dog extends Animal {

    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age, "Canine");
        this.breed = breed;
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " barks: Woof! Woof!");
    }

    public void fetch() {
        System.out.println(getName() + " is fetching the ball");
    }

    public void wagTail() {
        System.out.println(getName() + " is wagging tail happily");
    }

    public String getBreed() {
        return breed;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " is eating dog food");
    }
}
