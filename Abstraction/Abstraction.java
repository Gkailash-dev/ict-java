package Abstraction;

abstract class Employee {
        String name;
        
        public Employee(String name) {
            this.name = name;
            
        }

       void displayName() {
            System.out.println("Employee Name: " + name);
        }
        abstract void calculateSalary();

}

class  Developer extends Employee{
    public Developer(String name) {
        super(name);
        
    }
   
    void calculateSalary() {
      System.out.println("Developer salary is 10000");

    }

}
class Tester extends Employee{
    public Tester(String name) {
        super(name);
        
    }
   
    void calculateSalary() {
      System.out.println("Tester salary is 8000");

    }

}




public class Abstraction {
    public static void main(String[] args) {
        Employee emp1 = new Developer("John");
        emp1.displayName();
        emp1.calculateSalary();
        Employee emp2 = new Tester("Jane");
        emp2.displayName();
        emp2.calculateSalary();

    }
    
}
