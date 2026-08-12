package path2.polymorphishm;


class Animal{
    public void sound(){
        System.out.println("common sound");
    }
}


class Dog extends Animal{
    public void sound(){
        System.out.println("Dog barks");
    }
}
public class Override {
    
    public static void main(String[] args) {
       Dog animal = new Dog();
       animal.sound();
    }
    
}
