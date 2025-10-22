package interview;

public class Outer {
    private class Inner {
        void sayHi() {
            System.out.println("Hi from private class");
        }
    }

    void useInner() {
  
        Inner i = new Inner();
        i.sayHi();
    }
    public static void main(String[]args) {
    	Outer ot=new Outer();
    	ot.useInner();
    }
    
}



