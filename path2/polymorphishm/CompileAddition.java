package path2.polymorphishm;

class Addition{
    public void add(int a,int b){
        System.out.println("Addition of two numbers: "+(a+b));  

    }
    public void add(int a,int b,int c){
        System.out.println("Addition of three numbers: "+(a+b+c));  
    }
}



public class CompileAddition {

    public static void main(String[] args) {
        Addition add = new Addition();
       
        add.add(20,20);
        
    }
    
}
