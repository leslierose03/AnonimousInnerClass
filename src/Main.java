import java.util.*;


// Class 1 Helper class
 class Demo {

    // Method of helper class
    public void show() {
        // Print statement
        System.out.println(
                "i am in show method of super class");
    }

}


    public class Main {
        public static void main(String[] args) {
            // Calling show() method inside main() method
            Demo d = new Demo(){
                public void show()
                {
                    // Print statement
                    System.out.println(
                            "i am in show meth");
                }
            };
            d.show();
        }
    }
    // Method 2 Main driver method



