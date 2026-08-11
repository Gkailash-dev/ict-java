package path2;

public class Student {


    static {
        System.out.println("Static block executed");
    }
     private int rollNo=1;
        public void display() {
        System.out.println("Roll No: " + rollNo);
    }
    
    

}