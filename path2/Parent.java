package path2;

interface Interfacezeru{
   
 void hello();
     
  
    
    
  }
    
interface Interdivaker{
    public void diva();
    default void hi(){
        System.out.println("Default method in Interdivaker");
    }
    
}   

class P implements Interfacezeru,Interdivaker{
    public void hello(){
        System.out.println("Hello from Interfacezeru");
    }
    
    public void diva(){
        System.out.println("Hello from Interdivaker");
    }
    super.hi();
    
}


public class Parent {
    public static void main(String[] args) {
        P obj = new P();
        obj.hello();
       
    }
    
}
---++



{/HM&N}
