package path2;

class Student1{
    private int rollno;
    private String name;
    public Student1(int rollno, String name){
        this.rollno = rollno;
        this.name = name;
        System.out.println("Student1 object created with rollno: " + rollno + " and name: " + name);
    }
    public void setRollno(int rollno){
        this.rollno = rollno;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getRollno(){
        return rollno;
    }
    public String getName(){
        return name;
    }
   
   

}

public class main {
    
    public static void main(String[] args) {
        Student1 student = new Student1(1, "John Doe");
       
      
    }
    
}
