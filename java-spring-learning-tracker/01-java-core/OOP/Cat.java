public class Cat extends Animal {

    private boolean isIndoor;

    public Cat(String name, int age, boolean isIndoor) {
        super(name, age, "Feline");
        this.isIndoor = isIndoor;
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " meows: Meow! Meow!");
    }

    public void purr() {
        System.out.println(getName() + " is purring contentedly");
    }

    public void climb() {
        if (!isIndoor) {
            System.out.println(getName() + " is climbing a tree");
        } else {
            System.out.println(getName() + " is climbing the cat tower");
        }
    }

    public boolean isIndoor() {
        return isIndoor;
    }

    public void setIndoor(boolean indoor) {
        isIndoor = indoor;
    }
}
