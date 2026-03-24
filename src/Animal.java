abstract  class Animal {
    public abstract void makeSound();

    public void sleep(){
        System.out.println("ZZzzzzzzzzzzzzzzzzzzz");
    }
}
class Dog extends Animal {
    @Override
    public void makeSound(){
        System.out.println("The dog barks");
    }
}
class Cat extends Animal {
    @Override
    public void makeSound(){
        System.out.println("The cat meows");
    }
}
