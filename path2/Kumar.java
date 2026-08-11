package path2;

public class Kumar {

    public class Inner{
        void display(){
            System.out.println("This is an inner class");
        }
    }

    public void show(){
        Inner inner = new Inner();
        inner.display();
    }
   
    public static void main(String[] args) {
        Kumar outer = new Kumar();
        outer.show();

    
}
}