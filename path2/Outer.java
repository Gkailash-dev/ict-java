package path2;


public class Outer {
    private class Inner{
        public int display(){
            System.out.println("This is an inner class");
            return 0;
        }
    }
    void show(){
        Inner inner = new Inner();
        inner.display();
   }
    public static void main(String[] args) {
        Outer outer = new Outer();
        outer.show();
    }
}